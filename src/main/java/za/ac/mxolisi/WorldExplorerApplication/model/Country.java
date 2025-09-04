package za.ac.mxolisi.WorldExplorerApplication.model;

import java.util.List;

public class Country {

    private String name;
    private String capital;
    private String region;
    private Long population;
    private String flagUrl;
    private List<String> languages;
    private List<String> currencies;
    private List<String> borders;
    private String mapUrl;

    public Country() {
    }

    public Country(String name, String capital, String region, Long population, String flagUrl, List<String> languages, List<String> currencies, List<String> borders, String mapUrl) {
        this.name = name;
        this.capital = capital;
        this.region = region;
        this.population = population;
        this.flagUrl = flagUrl;
        this.languages = languages;
        this.currencies = currencies;
        this.borders = borders;
        this.mapUrl = mapUrl;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public Long getPopulation() {
        return population;
    }

    public void setPopulation(Long population) {
        this.population = population;
    }

    public String getFlagUrl() {
        return flagUrl;
    }

    public void setFlagUrl(String flagUrl) {
        this.flagUrl = flagUrl;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public List<String> getCurrencies() {
        return currencies;
    }

    public void setCurrencies(List<String> currencies) {
        this.currencies = currencies;
    }

    public List<String> getBorders() {
        return borders;
    }

    public void setBorders(List<String> borders) {
        this.borders = borders;
    }

    public String getMapUrl() {
        return mapUrl;
    }

    public void setMapUrl(String mapUrl) {
        this.mapUrl = mapUrl;
    }

    @Override
    public String toString() {
        return "Country{" +
                "name='" + name + '\'' +
                ", capital='" + capital + '\'' +
                ", region='" + region + '\'' +
                ", population=" + population +
                ", flagUrl='" + flagUrl + '\'' +
                ", languages=" + languages +
                ", currencies=" + currencies +
                ", borders=" + borders +
                ", mapUrl='" + mapUrl + '\'' +
                '}';
    }
}
