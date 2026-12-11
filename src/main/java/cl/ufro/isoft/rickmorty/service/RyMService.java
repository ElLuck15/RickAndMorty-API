package cl.ufro.isoft.rickmorty.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.ufro.isoft.rickmorty.client.RyMApiClient;
import cl.ufro.isoft.rickmorty.dto.EpisodeSummary;
import cl.ufro.isoft.rickmorty.dto.EpisodeSummary.RyMEpisodeApiResponse;

@Service
public class RyMService {
    private final RyMApiClient apiClient;

    public RyMService(RyMApiClient apiClient){
        this.apiClient = apiClient;
    }

    public List<EpisodeSummary> getEpisodesBySeason(int season) {
        List<RyMEpisodeApiResponse.RyMEpisode> rawEpisodes = apiClient.getEpisodesBySeason(season);

        return rawEpisodes.stream()
                .map(ep -> new EpisodeSummary(
                        ep.getEpisode(),
                        ep.getName(),
                        ep.getAirDate(),
                        ep.getCharacters() != null ? ep.getCharacters().size() : 0
                ))
                .toList();
    }
}