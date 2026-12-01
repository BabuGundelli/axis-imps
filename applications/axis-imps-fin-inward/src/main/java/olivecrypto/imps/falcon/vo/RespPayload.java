package olivecrypto.imps.falcon.vo;

import java.util.List;

public class RespPayload {
	public String responseRecordVersion;
	public String scoreCount;
	public List<ScoreDtl> scoreDetails;
	public List<SegmentId> segmentID1_3;
	public Filler1 filler1;
	public List<SegmentId> segmentID4_7;
	public Filler2 filler2;
	public SegmentId segmentID8;
	public String filler3;
	public String decisionCount;
	public List<Decisions1_10> decisions1_10;
	public String scoringServerId;
}
