package com.sanwariya999.Utility;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for Pana Family Chart.
 * Maps any 3-digit panna to its full family using a fixed chart.
 * IMPORTANT: All families must come from the official Pana Family Chart.
 * Do NOT auto-generate pannas using formulas, permutations, or digit sums.
 */
public class PanaFamilyChart {

    // key: panna (3-digit), value: list of all pannas in that family
    private static final Map<String, List<String>> FAMILY_MAP = new HashMap<>();

    static {
        initializeFamilies();
    }

    private static void putFamily(String familyKey, List<String> pannas) {
        FAMILY_MAP.put(familyKey, pannas);
        for (String p : pannas) {
            FAMILY_MAP.put(p, pannas);
        }
    }

    private static void initializeFamilies() {
        // === REAL FAMILY DATA FROM CHART ===
        putFamily("111", Arrays.asList("111","116","166","666"));
        putFamily("112", Arrays.asList("112","117","126","167","266","667"));
        putFamily("113", Arrays.asList("113","118","136","168","366","668"));
        putFamily("114", Arrays.asList("114","119","146","169","466","669"));
        putFamily("115", Arrays.asList("110","115","156","160","566","660"));
        putFamily("122", Arrays.asList("122","127","177","226","267","677"));
        putFamily("123", Arrays.asList("123","128","137","178","236","268","367","678"));
        putFamily("124", Arrays.asList("124","129","147","179","246","269","467","679"));
        putFamily("125", Arrays.asList("120","125","157","170","256","260","567","670"));
        putFamily("133", Arrays.asList("133","138","188","336","368","688"));
        putFamily("134", Arrays.asList("134","139","148","189","346","369","468","689"));
        putFamily("135", Arrays.asList("130","135","158","180","356","360","568","680"));
        putFamily("144", Arrays.asList("144","149","199","446","469","699"));
        putFamily("145", Arrays.asList("140","145","159","190","456","460","569","690"));
        putFamily("155", Arrays.asList("100","150","155","556","560","600"));
        putFamily("222", Arrays.asList("222","227","277","777"));
        putFamily("223", Arrays.asList("223","228","237","278","377","778"));
        putFamily("224", Arrays.asList("224","229","247","279","477","779"));
        putFamily("225", Arrays.asList("220","225","257","270","577","770"));
        putFamily("233", Arrays.asList("233","238","288","337","378","788"));
        putFamily("234", Arrays.asList("234","239","248","289","347","379","478","789"));
        putFamily("235", Arrays.asList("230","235","258","280","357","370","578","780"));
        putFamily("244", Arrays.asList("244","249","299","447","479","799"));
        putFamily("245", Arrays.asList("240","245","259","290","457","470","579","790"));
        putFamily("255", Arrays.asList("200","250","255","557","570","700"));
        putFamily("333", Arrays.asList("333","338","388","888"));
        putFamily("334", Arrays.asList("334","339","348","389","488","889"));
        putFamily("335", Arrays.asList("330","335","358","380","588","880"));
        putFamily("344", Arrays.asList("344","349","399","448","489","899"));
        putFamily("345", Arrays.asList("340","345","359","390","458","480","589","890"));
        putFamily("355", Arrays.asList("300","350","355","558","580","800"));
        putFamily("444", Arrays.asList("444","449","499","999"));
        putFamily("445", Arrays.asList("440","445","459","490","599","990"));
        putFamily("455", Arrays.asList("400","450","455","559","590","900"));
        putFamily("555", Arrays.asList("000","500","550","555"));
    }

    /**
     * Return full family pannas for the given 3-digit panna.
     * @param panna 3-digit panna string (e.g. "128")
     * @return List of all pannas in that family, or empty list if not found
     */
    public static List<String> getFamilyForPanna(String panna) {
        if (panna == null || panna.length() != 3) return new ArrayList<>();
        try {
            String normalized = String.format("%03d", Integer.parseInt(panna));
            List<String> fam = FAMILY_MAP.get(normalized);
            return fam == null ? new ArrayList<>() : new ArrayList<>(fam);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}

