package kr.kro.projectbpm.common.util;

public class MaskingUtils {
    private MaskingUtils() {} // 유틸 클래스 인스턴스화 방지
    /**
     * ID의 뒤 절반을 '*'로 마스킹함
     *
     * @param userId 마스킹할 ID
     * @return 마스킹된 ID
     */
    public static String encodeId(String userId) {
        String result = userId.substring(0, userId.length()/2);
        while(result.length()<userId.length()) result+='*';
        return result;
    }
}
