package za.ac.mxolisi.WorldExplorerApplication.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import za.ac.mxolisi.WorldExplorerApplication.model.Country;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class CountryController {

    private static final String API_URL_ALL =
            "https://restcountries.com/v3.1/all?fields=name,capital,region,population,flags,languages";

    private final RestTemplate restTemplate = new RestTemplate();

    // Index page with search, filter, sort, pagination
    @GetMapping("/")
    public String index(
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "region", required = false) String region,
            @RequestParam(value = "sortBy", required = false) String sortBy,
            @RequestParam(value = "page", defaultValue = "1") int page,
            Model model) {

        List<Country> countries = new ArrayList<>();

        try {
            // Fetch data from API
            List<Map<String, Object>> response = Arrays.asList(
                    restTemplate.getForObject(API_URL_ALL, Map[].class)
            );

            if (response != null && !response.isEmpty()) {
                countries = response.stream()
                        .map(this::mapToCountry)
                        .collect(Collectors.toList());

                // Search filter
                if (search != null && !search.isEmpty()) {
                    countries = countries.stream()
                            .filter(c -> c.getName().toLowerCase().contains(search.toLowerCase()))
                            .collect(Collectors.toList());
                }

                // Region filter
                if (region != null && !region.isEmpty()) {
                    countries = countries.stream()
                            .filter(c -> c.getRegion().equalsIgnoreCase(region))
                            .collect(Collectors.toList());
                }

                // Sorting
                if (sortBy != null) {
                    switch (sortBy) {
                        case "name":
                            countries.sort(Comparator.comparing(Country::getName));
                            break;
                        case "population":
                            countries.sort(Comparator.comparingLong(Country::getPopulation).reversed());
                            break;
                    }
                }

                if (countries.isEmpty()) {
                    model.addAttribute("errorMessage", "No countries match your search/filter.");
                }

            } else {
                model.addAttribute("errorMessage", "No countries found from the API.");
            }

        } catch (HttpClientErrorException e) {
            model.addAttribute("errorMessage", "API request failed: " + e.getStatusCode());
        } catch (ResourceAccessException e) {
            model.addAttribute("errorMessage", "Unable to access the API. Check your network.");
        } catch (Exception e) {
            model.addAttribute("errorMessage", "An unexpected error occurred. Please try again later.");
        }

        // Pagination
        int pageSize = 10;
        int totalPages = (int) Math.ceil((double) countries.size() / pageSize);
        page = Math.max(1, Math.min(page, totalPages));
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, countries.size());
        List<Country> paginatedCountries = countries.subList(start, end);

        model.addAttribute("countries", paginatedCountries);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("search", search);
        model.addAttribute("region", region);
        model.addAttribute("sortBy", sortBy);

        return "index";
    }

    // Country details page
    @GetMapping("/country")
    public String countryDetails(@RequestParam("name") String name, Model model) {
        try {
            String url = "https://restcountries.com/v3.1/name/{name}?fullText=true";
            List<Map<String, Object>> response = Arrays.asList(
                    restTemplate.getForObject(url, Map[].class, name)
            );

            if (response == null || response.isEmpty()) {
                model.addAttribute("errorMessage", "Country details not found.");
                return "country";
            }

            Map<String, Object> data = response.get(0);
            Country country = mapToCountryDetail(data);
            model.addAttribute("country", country);

        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error fetching country details.");
        }

        return "country";
    }

    // Map basic country info for index page
    private Country mapToCountry(Map<String, Object> data) {
        Country country = new Country();

        Map<String, Object> nameMap = (Map<String, Object>) data.get("name");
        country.setName(nameMap != null ? (String) nameMap.getOrDefault("common", "N/A") : "N/A");

        List<String> capitals = (List<String>) data.get("capital");
        country.setCapital(capitals != null && !capitals.isEmpty() ? capitals.get(0) : "N/A");

        country.setRegion((String) data.getOrDefault("region", "N/A"));

        Object popObj = data.get("population");
        country.setPopulation(popObj instanceof Number ? ((Number) popObj).longValue() : 0);

        Map<String, Object> flags = (Map<String, Object>) data.get("flags");
        country.setFlagUrl(flags != null ? (String) flags.getOrDefault("png", "") : "");

        Map<String, String> languages = (Map<String, String>) data.get("languages");
        country.setLanguages(languages != null ? new ArrayList<>(languages.values())
                : Collections.singletonList("N/A"));

        return country;
    }

    // Map full country details for details page
    private Country mapToCountryDetail(Map<String, Object> data) {
        Country country = mapToCountry(data);

        Map<String, Object> currenciesMap = (Map<String, Object>) data.get("currencies");
        if (currenciesMap != null) {
            List<String> currencies = new ArrayList<>();
            currenciesMap.forEach((k, v) -> {
                Map<String, Object> cur = (Map<String, Object>) v;
                currencies.add(cur.getOrDefault("name", "N/A") + " (" + k + ")");
            });
            country.setCurrencies(currencies);
        } else {
            country.setCurrencies(Collections.singletonList("N/A"));
        }

        List<String> borders = (List<String>) data.get("borders");
        country.setBorders(borders != null ? borders : Collections.singletonList("N/A"));

        Map<String, Object> maps = (Map<String, Object>) data.get("maps");
        country.setMapUrl(maps != null ? (String) maps.getOrDefault("googleMaps", "") : "");

        return country;
    }
}
