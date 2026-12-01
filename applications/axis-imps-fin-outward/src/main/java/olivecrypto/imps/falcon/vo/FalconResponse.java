package olivecrypto.imps.falcon.vo;


public class FalconResponse {
	public String type;
	public RespMetadata metadata;
	public RespPayload payload;
	
	/*public static void main(String[] args) {
		String s = "{\r\n" + 
				"    \"type\": \"Falcon:ScoringResponse:Std\",\r\n" + 
				"    \"metadata\": {\r\n" + 
				"        \"FAI:FALCON_RESPONSE\": \"SUCCESS\",\r\n" + 
				"        \"FalconHeaderSegment\": {\r\n" + 
				"            \"appDataLen\": \"00001069\",\r\n" + 
				"            \"extHdrLen\": \"0036\",\r\n" + 
				"            \"transCode\": \"200000102\",\r\n" + 
				"            \"source\": \"PMAX      \",\r\n" + 
				"            \"dest\": \"tdriver   \",\r\n" + 
				"            \"error\": \"0000000000\",\r\n" + 
				"            \"filler\": \" \",\r\n" + 
				"            \"enExtHdr\": \"72db2fcc-3b27-41a1-ae60-2660eaaed442\"\r\n" + 
				"        }\r\n" + 
				"    },\r\n" + 
				"    \"payload\": {\r\n" + 
				"        \"responseRecordVersion\": \"4\",\r\n" + 
				"        \"scoreCount\": \" 1\",\r\n" + 
				"        \"scoreDetails\": [\r\n" + 
				"            {\r\n" + 
				"                \"scoreName\": \"FFM.FRD.CARD.INTEL    \",\r\n" + 
				"                \"errorCode\": \"   0\",\r\n" + 
				"                \"score\": \" 999\",\r\n" + 
				"                \"reason1\": \"  51\",\r\n" + 
				"                \"reason2\": \"   8\",\r\n" + 
				"                \"reason3\": \"9999\"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"scoreName\": \"                      \",\r\n" + 
				"                \"errorCode\": \"    \",\r\n" + 
				"                \"score\": \"    \",\r\n" + 
				"                \"reason1\": \"    \",\r\n" + 
				"                \"reason2\": \"    \",\r\n" + 
				"                \"reason3\": \"    \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"scoreName\": \"                      \",\r\n" + 
				"                \"errorCode\": \"    \",\r\n" + 
				"                \"score\": \"    \",\r\n" + 
				"                \"reason1\": \"    \",\r\n" + 
				"                \"reason2\": \"    \",\r\n" + 
				"                \"reason3\": \"    \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"scoreName\": \"                      \",\r\n" + 
				"                \"errorCode\": \"    \",\r\n" + 
				"                \"score\": \"    \",\r\n" + 
				"                \"reason1\": \"    \",\r\n" + 
				"                \"reason2\": \"    \",\r\n" + 
				"                \"reason3\": \"    \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"scoreName\": \"                      \",\r\n" + 
				"                \"errorCode\": \"    \",\r\n" + 
				"                \"score\": \"    \",\r\n" + 
				"                \"reason1\": \"    \",\r\n" + 
				"                \"reason2\": \"    \",\r\n" + 
				"                \"reason3\": \"    \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"scoreName\": \"                      \",\r\n" + 
				"                \"errorCode\": \"    \",\r\n" + 
				"                \"score\": \"    \",\r\n" + 
				"                \"reason1\": \"    \",\r\n" + 
				"                \"reason2\": \"    \",\r\n" + 
				"                \"reason3\": \"    \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"scoreName\": \"                      \",\r\n" + 
				"                \"errorCode\": \"    \",\r\n" + 
				"                \"score\": \"    \",\r\n" + 
				"                \"reason1\": \"    \",\r\n" + 
				"                \"reason2\": \"    \",\r\n" + 
				"                \"reason3\": \"    \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"scoreName\": \"                      \",\r\n" + 
				"                \"errorCode\": \"    \",\r\n" + 
				"                \"score\": \"    \",\r\n" + 
				"                \"reason1\": \"    \",\r\n" + 
				"                \"reason2\": \"    \",\r\n" + 
				"                \"reason3\": \"    \"\r\n" + 
				"            }\r\n" + 
				"        ],\r\n" + 
				"        \"segmentID1_3\": [\r\n" + 
				"            {\r\n" + 
				"                \"segmentID\": \"csr01071\"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"segmentID\": \"        \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"segmentID\": \"        \"\r\n" + 
				"            }\r\n" + 
				"        ],\r\n" + 
				"        \"filler1\": {\r\n" + 
				"            \"filler1_1\": \"  \",\r\n" + 
				"            \"filler1_2\": \"    \",\r\n" + 
				"            \"filler1_3\": \"  \"\r\n" + 
				"        },\r\n" + 
				"        \"segmentID4_7\": [\r\n" + 
				"            {\r\n" + 
				"                \"segmentID\": \"        \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"segmentID\": \"        \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"segmentID\": \"        \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"segmentID\": \"        \"\r\n" + 
				"            }\r\n" + 
				"        ],\r\n" + 
				"        \"filler2\": {\r\n" + 
				"            \"filler2_1\": \"    \",\r\n" + 
				"            \"filler2_2\": \"    \"\r\n" + 
				"        },\r\n" + 
				"        \"segmentID8\": {\r\n" + 
				"            \"segmentID\": \"        \"\r\n" + 
				"        },\r\n" + 
				"        \"filler3\": \"    \",\r\n" + 
				"        \"decisionCount\": \" 1\",\r\n" + 
				"        \"decisions1_10\": [\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"origAcctCase                    \",\r\n" + 
				"                \"code\": \"force                           \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            },\r\n" + 
				"            {\r\n" + 
				"                \"type\": \"                                \",\r\n" + 
				"                \"code\": \"                                \"\r\n" + 
				"            }\r\n" + 
				"        ],\r\n" + 
				"        \"scoringServerId\": \"    \"\r\n" + 
				"    }\r\n" + 
				"}";
		
		Gson g = new Gson();
		FalconResponse resp = g.fromJson(s, FalconResponse.class);
		
		System.out.println(g.toJson(resp));
		
	}*/
}
