package com.sanwariya999.Utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Digit-wise predefined charts for SP/DP/TP pannas.
 *
 * IMPORTANT:
 * - Sare SP / DP / TP pannas fixed chart se liye gaye hain,
 *   mathematical combination se kuch bhi generate nahi ho raha.
 * - Har digit (0–9) ke liye SP, DP, TP list exactly us chart ke hisaab se hai
 *   jo tumne share kiya (ALL SP DP TP PANNA CHARTS).
 */
public class SPDPTPChart {

    // SP Chart: digit -> list of SP pannas
    private static final Map<String, List<String>> SP_CHART = new HashMap<>();

    // DP Chart: digit -> list of DP pannas
    private static final Map<String, List<String>> DP_CHART = new HashMap<>();

    // TP Chart: digit -> list of TP pannas (ddd)
    private static final Map<String, List<String>> TP_CHART = new HashMap<>();

    static {
        initializeCharts();
    }

    private static void initializeCharts() {
        initializeSpChart();
        initializeDpChart();
        initializeTpChart();
    }

    // ---------- SP (Single Patti) chart ----------

    private static void initializeSpChart() {
        // Ank 1
        addSp("1", "128","137","146","236","245","290","380","470","489","560","678","579");

        // Ank 2
        addSp("2", "129","138","147","156","237","246","345","390","480","570","679","589");

        // Ank 3
        addSp("3", "120","139","148","157","238","247","256","346","490","580","670","689");

        // Ank 4
        addSp("4", "130","149","158","167","239","248","257","347","356","590","680","789");

        // Ank 5
        addSp("5", "140","159","168","230","249","258","267","348","357","456","690","780");

        // Ank 6
        addSp("6", "123","150","169","178","240","259","268","349","358","457","367","790");

        // Ank 7
        addSp("7", "124","160","179","250","269","278","340","359","368","458","467","890");

        // Ank 8
        addSp("8", "125","134","170","189","260","279","350","369","378","459","567","468");

        // Ank 9
        addSp("9", "126","135","180","234","270","289","360","379","450","469","478","568");

        // Ank 0
        addSp("0", "127","136","190","235","280","279","370","479","460","569","389","578");
    }

    private static void addSp(String digit, String... pannas) {
        List<String> list = new ArrayList<>();
        Collections.addAll(list, pannas);
        SP_CHART.put(digit, list);
    }

    // ---------- DP (Double Patti) chart ----------

    private static void initializeDpChart() {
        // Ank 1
        addDp("1", "100","119","155","227","335","344","399","588","669");

        // Ank 2
        addDp("2", "200","110","228","255","336","499","660","688","778");

        // Ank 3
        addDp("3", "300","166","229","337","355","445","599","779","788");

        // Ank 4
        addDp("4", "400","112","220","266","338","446","455","699","770");

        // Ank 5
        addDp("5", "500","113","122","177","339","366","447","799","889");

        // Ank 6
        addDp("6", "600","114","277","330","448","466","556","880","899");

        // Ank 7
        addDp("7", "700","115","133","188","223","377","449","557","566");

        // Ank 8
        addDp("8", "800","116","224","233","288","440","477","558","990");

        // Ank 9
        addDp("9", "900","117","144","199","225","388","559","577","667");

        // Ank 0  (chart me diya hua sequence)
        addDp("0", "550","668","244","299","226","488","550","677","118");
    }

    private static void addDp(String digit, String... pannas) {
        List<String> list = new ArrayList<>();
        Collections.addAll(list, pannas);
        DP_CHART.put(digit, list);
    }

    // ---------- TP (Triple Patti) chart ----------

    private static void initializeTpChart() {
        // Ank 1 -> 777
        TP_CHART.put("1", Collections.singletonList("777"));

        // Ank 2 -> 444
        TP_CHART.put("2", Collections.singletonList("444"));

        // Ank 3 -> 111
        TP_CHART.put("3", Collections.singletonList("111"));

        // Ank 4 -> 888
        TP_CHART.put("4", Collections.singletonList("888"));

        // Ank 5 -> 555
        TP_CHART.put("5", Collections.singletonList("555"));

        // Ank 6 -> 222
        TP_CHART.put("6", Collections.singletonList("222"));

        // Ank 7 -> 999
        TP_CHART.put("7", Collections.singletonList("999"));

        // Ank 8 -> 666
        TP_CHART.put("8", Collections.singletonList("666"));

        // Ank 9 -> 333
        TP_CHART.put("9", Collections.singletonList("333"));

        // Ank 0 -> 000
        TP_CHART.put("0", Collections.singletonList("000"));
    }

    // ---------- Public helpers ----------

    public static List<String> getSpPannasForDigit(String digit) {
        if (digit == null || digit.length() != 1 || !Character.isDigit(digit.charAt(0))) {
            return new ArrayList<>();
        }
        List<String> pannas = SP_CHART.get(digit);
        return pannas == null ? new ArrayList<>() : new ArrayList<>(pannas);
    }

    public static List<String> getDpPannasForDigit(String digit) {
        if (digit == null || digit.length() != 1 || !Character.isDigit(digit.charAt(0))) {
            return new ArrayList<>();
        }
        List<String> pannas = DP_CHART.get(digit);
        return pannas == null ? new ArrayList<>() : new ArrayList<>(pannas);
    }

    public static List<String> getTpPannasForDigit(String digit) {
        if (digit == null || digit.length() != 1 || !Character.isDigit(digit.charAt(0))) {
            return new ArrayList<>();
        }
        List<String> pannas = TP_CHART.get(digit);
        return pannas == null ? new ArrayList<>() : new ArrayList<>(pannas);
    }

    // Optional: runtime update methods (if kabhi backend se load karna ho)

    public static void updateSpChartForDigit(String digit, List<String> pannas) {
        if (digit != null && digit.length() == 1 && Character.isDigit(digit.charAt(0))) {
            SP_CHART.put(digit, new ArrayList<>(pannas));
        }
    }

    public static void updateDpChartForDigit(String digit, List<String> pannas) {
        if (digit != null && digit.length() == 1 && Character.isDigit(digit.charAt(0))) {
            DP_CHART.put(digit, new ArrayList<>(pannas));
        }
    }

    public static Map<String, List<String>> getAllSpChart() {
        return new HashMap<>(SP_CHART);
    }

    public static Map<String, List<String>> getAllDpChart() {
        return new HashMap<>(DP_CHART);
    }
}
