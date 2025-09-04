package za.ac.mxolisi.WorldExplorerApplication.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import za.ac.mxolisi.WorldExplorerApplication.model.Country;

import java.util.Arrays;
import java.util.List;

@Service
public class CountryService {
    private static final String API_URL = "https://restcountries.com/v3.1/all";

    public List<Country> getAllCountries() {
        RestTemplate restTemplate = new RestTemplate();
        Country[] countries = restTemplate.getForObject(API_URL, Country[].class);
        return Arrays.asList(countries);
    }
}
