package com.obigin.leaderboard.service;

import com.obigin.leaderboard.dto.LeaderBoardMetaRequest;
import com.obigin.leaderboard.model.LeaderBoard;
import com.obigin.leaderboard.model.LeaderBoardMeta;
import com.obigin.leaderboard.repository.LeaderBoardMetaRepo;
import com.obigin.leaderboard.repository.LeaderBoardRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
public class LeaderBoardService {
    LeaderBoardMetaRepo leaderBoardMetaRepo;
    LeaderBoardRepo leaderBoardRepo;
    S3Service s3Service;

    public LeaderBoardService(LeaderBoardMetaRepo leaderBoardMetaRep, LeaderBoardRepo leaderBoardRepo, S3Service s3Service) {
        this.leaderBoardMetaRepo = leaderBoardMetaRep;
        this.leaderBoardRepo = leaderBoardRepo;
        this.s3Service = s3Service;
    }

    public LeaderBoardMeta createLeaderBoard(LeaderBoardMetaRequest leaderBoardMetaRequest, MultipartFile icon) {

        String url = "";
        if(icon.isEmpty()) {
            // get from Moitribe Game DB
        }else{
            try {
                url = s3Service.uploadFile(icon);
            } catch (Exception e) {

            }
        }

        LeaderBoardMeta leaderBoardMeta = LeaderBoardMeta.builder()
                .gameId(leaderBoardMetaRequest.getGameId())
                .iconURL(url)
                .sort(leaderBoardMetaRequest.getSort())
                .minValue(leaderBoardMetaRequest.getMinValue())
                .maxValue(leaderBoardMetaRequest.getMaxValue())
                .name(leaderBoardMetaRequest.getName())
                .enabled(leaderBoardMetaRequest.getEnabled())
                .build();

        return Optional.of(leaderBoardMetaRepo.save(leaderBoardMeta)).orElse(null);
    }

    public List<LeaderBoard> getLeaderBoard(String leaderBoardId) {
        LeaderBoardMeta leaderBoardMeta = leaderBoardMetaRepo.findById(leaderBoardId).orElse(null);
        List<LeaderBoard> leaderBoards = null;

        if(leaderBoardMeta == null) {
//            Not present in DB, Invalid request
            return null;
        }

        Integer sort = leaderBoardMeta.getSort();

        if(sort == null ||sort == 0) {
            //Ascending
            leaderBoards = leaderBoardRepo.findAllByLeaderboardIdOrderByScoreAsc(leaderBoardId);
        }else {
            //Descending
            leaderBoards = leaderBoardRepo.findAllByLeaderboardIdOrderByScoreDesc(leaderBoardId);
        }
        return Optional.of(leaderBoards).orElse(null);
    }

    public LeaderBoardMeta getLeaderBoardMeta(String id) {
        Optional<LeaderBoardMeta> opt = leaderBoardMetaRepo.findById(id);
        return opt.orElse(null);
    }

    public LeaderBoard submitScore(String moitribePlayerId, String leaderboardId, Integer score) {
        return leaderBoardRepo.findByMoitribePlayerIdAndLeaderboardId(moitribePlayerId, leaderboardId)
                .map(existing -> {
                    Integer old = existing.score;
                    if (old == null || (score != null && score > old)) {
                        existing.score = score;
                        return leaderBoardRepo.save(existing);
                    }
                    return existing; // no change
                })
                .orElseGet(() -> {
                    LeaderBoard newRecord = LeaderBoard.builder()
                            .moitribePlayerId(moitribePlayerId)
                            .leaderboardId(leaderboardId)
                            .score(score)
                            .build();
                    return leaderBoardRepo.save(newRecord);
                });
    }

}
