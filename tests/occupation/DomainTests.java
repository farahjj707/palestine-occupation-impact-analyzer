package occupation;
public class DomainTests {
    static void check(boolean value, String message) {
        if (!value) throw new AssertionError(message);
    }
    public static void main(String[] args) {
        RegionData.arrayofregion.clear();
        RegionData r = new RegionData("demo-date", "Demo", new Warstates(0,0,0));
        r.addregion("Second","another-date",0,0,0);
        RegionData second = RegionData.arrayofregion.get(1);
        check(second.region.equals("Second") && second.data.equals("another-date"), "Region/date order");
        EducationImpact e = new EducationImpact(r,8,0);
        check(!e.status, "Education threshold");
        e.update(1,1);
        check(e.status, "Education status recomputed");
        HealthcareImpact h = new HealthcareImpact(r,1,1000);
        check(!h.status, "Health threshold");
        h.update(1,1);
        check(h.status, "Health status recomputed");
        check(RegionData.arrayofregion.size()==2, "Impact records must not duplicate regions");
        System.out.println("Domain tests passed");
    }
}
