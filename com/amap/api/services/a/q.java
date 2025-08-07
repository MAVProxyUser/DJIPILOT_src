package com.amap.api.services.a;

import com.amap.api.services.busline.BusLineItem;
import com.amap.api.services.busline.BusStationItem;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.district.DistrictItem;
import com.amap.api.services.geocoder.AoiItem;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.poisearch.IndoorData;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiItemExtension;
import com.amap.api.services.poisearch.SubPoiItem;
import com.amap.api.services.route.BusPath;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.BusStep;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.Doorway;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.DriveStep;
import com.amap.api.services.route.RailwaySpace;
import com.amap.api.services.route.RailwayStationItem;
import com.amap.api.services.route.RidePath;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteBusLineItem;
import com.amap.api.services.route.RouteBusWalkItem;
import com.amap.api.services.route.RouteRailwayItem;
import com.amap.api.services.route.RouteSearchCity;
import com.amap.api.services.route.TaxiItem;
import com.amap.api.services.route.TruckPath;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.TruckStep;
import com.amap.api.services.route.WalkRouteResult;
import com.amap.api.services.route.WalkStep;
import com.amap.api.services.routepoisearch.RoutePOIItem;
import com.amap.api.services.traffic.TrafficStatusInfo;
import com.amap.api.services.traffic.TrafficStatusResult;
import com.amap.api.services.weather.LocalWeatherForecast;
import com.amap.api.services.weather.LocalWeatherLive;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class q {
    private static String[] a;

    static {
    }

    private static List A(JSONObject jSONObject0) throws JSONException {
        List list0 = new ArrayList();
        if(jSONObject0 == null) {
            return list0;
        }
        JSONArray jSONArray0 = jSONObject0.optJSONArray("via_stops");
        if(jSONArray0 == null) {
            return list0;
        }
        for(int v = 0; v < jSONArray0.length(); ++v) {
            JSONObject jSONObject1 = jSONArray0.optJSONObject(v);
            if(jSONObject1 != null) {
                list0.add(q.z(jSONObject1));
            }
        }
        return list0;
    }

    private static List B(JSONObject jSONObject0) throws JSONException {
    }

    private static List C(JSONObject jSONObject0) throws JSONException {
    }

    private static RailwaySpace D(JSONObject jSONObject0) throws JSONException {
        return new RailwaySpace(q.a(jSONObject0, "code"), q.k(q.a(jSONObject0, "cost")));
    }

    private static TaxiItem E(JSONObject jSONObject0) throws JSONException {
    }

    private static List F(JSONObject jSONObject0) throws JSONException {
        List list0 = new ArrayList();
        if(jSONObject0 == null) {
            return list0;
        }
        if(!jSONObject0.has("photos")) {
            return list0;
        }
        JSONArray jSONArray0 = jSONObject0.optJSONArray("photos");
        for(int v = 0; v < jSONArray0.length(); ++v) {
            JSONObject jSONObject1 = jSONArray0.optJSONObject(v);
            Photo photo0 = new Photo();
            photo0.setTitle(q.a(jSONObject1, "title"));
            photo0.setUrl(q.a(jSONObject1, "url"));
            list0.add(photo0);
        }
        return list0;
    }

    private static RoutePOIItem G(JSONObject jSONObject0) throws JSONException {
    }

    private static RidePath H(JSONObject jSONObject0) throws AMapException {
    }

    private static TrafficStatusInfo I(JSONObject jSONObject0) throws AMapException {
    }

    public static BusRouteResult a(String s) throws AMapException {
        try {
            JSONObject jSONObject0 = new JSONObject(s);
            if(!jSONObject0.has("route")) {
                return null;
            }
            BusRouteResult busRouteResult0 = new BusRouteResult();
            JSONObject jSONObject1 = jSONObject0.optJSONObject("route");
            if(jSONObject1 == null) {
                return busRouteResult0;
            }
            busRouteResult0.setStartPos(q.b(jSONObject1, "origin"));
            busRouteResult0.setTargetPos(q.b(jSONObject1, "destination"));
            busRouteResult0.setTaxiCost(q.k(q.a(jSONObject1, "taxi_cost")));
            if(!jSONObject1.has("transits")) {
                return busRouteResult0;
            }
            JSONArray jSONArray0 = jSONObject1.optJSONArray("transits");
            if(jSONArray0 == null) {
                return busRouteResult0;
            }
            busRouteResult0.setPaths(q.a(jSONArray0));
            return busRouteResult0;
        }
        catch(JSONException unused_ex) {
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static String a(JSONObject jSONObject0, String s) throws JSONException {
    }

    public static ArrayList a(JSONObject jSONObject0) throws JSONException, NumberFormatException {
    }

    public static ArrayList a(JSONObject jSONObject0, boolean z) throws JSONException {
    }

    public static List a(JSONArray jSONArray0) throws JSONException {
        List list0 = new ArrayList();
        if(jSONArray0 == null) {
            return list0;
        }
        for(int v = 0; v < jSONArray0.length(); ++v) {
            BusPath busPath0 = new BusPath();
            JSONObject jSONObject0 = jSONArray0.optJSONObject(v);
            if(jSONObject0 != null) {
                busPath0.setCost(q.k(q.a(jSONObject0, "cost")));
                busPath0.setDuration(q.m(q.a(jSONObject0, "duration")));
                busPath0.setNightBus(q.n(q.a(jSONObject0, "nightflag")));
                busPath0.setWalkDistance(q.k(q.a(jSONObject0, "walking_distance")));
                busPath0.setDistance(q.k(q.a(jSONObject0, "distance")));
                JSONArray jSONArray1 = jSONObject0.optJSONArray("segments");
                if(jSONArray1 != null) {
                    ArrayList arrayList0 = new ArrayList();
                    float f = 0.0f;
                    float f1 = 0.0f;
                    for(int v1 = 0; v1 < jSONArray1.length(); ++v1) {
                        JSONObject jSONObject1 = jSONArray1.optJSONObject(v1);
                        if(jSONObject1 != null) {
                            BusStep busStep0 = q.o(jSONObject1);
                            if(busStep0 != null) {
                                arrayList0.add(busStep0);
                                if(busStep0.getWalk() != null) {
                                    f1 += busStep0.getWalk().getDistance();
                                }
                                if(busStep0.getBusLines() != null && busStep0.getBusLines().size() > 0) {
                                    f += ((RouteBusLineItem)busStep0.getBusLines().get(0)).getDistance();
                                }
                            }
                        }
                    }
                    busPath0.setSteps(arrayList0);
                    busPath0.setBusDistance(f);
                    busPath0.setWalkDistance(f1);
                    list0.add(busPath0);
                }
            }
        }
        return list0;
    }

    public static void a(PoiItem poiItem0, JSONObject jSONObject0) throws JSONException {
    }

    private static void a(RegeocodeAddress regeocodeAddress0) {
    }

    public static void a(DriveStep driveStep0, JSONObject jSONObject0) throws AMapException {
    }

    public static void a(RouteSearchCity routeSearchCity0, JSONObject jSONObject0) throws AMapException {
    }

    public static void a(TruckStep truckStep0, JSONObject jSONObject0) throws AMapException {
    }

    public static void a(JSONArray jSONArray0, RegeocodeAddress regeocodeAddress0) throws JSONException {
    }

    public static void a(JSONArray jSONArray0, ArrayList arrayList0, DistrictItem districtItem0) throws JSONException {
    }

    public static void a(JSONObject jSONObject0, RegeocodeAddress regeocodeAddress0) throws JSONException {
    }

    public static LatLonPoint b(JSONObject jSONObject0, String s) throws JSONException {
        if(jSONObject0 == null) {
            return null;
        }
        return jSONObject0.has(s) ? q.g(jSONObject0.optString(s)) : null;
    }

    public static DriveRouteResult b(String s) throws AMapException {
        JSONArray jSONArray3;
        JSONArray jSONArray2;
        try {
            JSONObject jSONObject0 = new JSONObject(s);
            if(!jSONObject0.has("route")) {
                return null;
            }
            DriveRouteResult driveRouteResult0 = new DriveRouteResult();
            JSONObject jSONObject1 = jSONObject0.optJSONObject("route");
            if(jSONObject1 == null) {
                return driveRouteResult0;
            }
            driveRouteResult0.setStartPos(q.b(jSONObject1, "origin"));
            driveRouteResult0.setTargetPos(q.b(jSONObject1, "destination"));
            driveRouteResult0.setTaxiCost(q.k(q.a(jSONObject1, "taxi_cost")));
            if(!jSONObject1.has("paths")) {
                return driveRouteResult0;
            }
            JSONArray jSONArray0 = jSONObject1.optJSONArray("paths");
            if(jSONArray0 == null) {
                return driveRouteResult0;
            }
            ArrayList arrayList0 = new ArrayList();
            int v = 0;
            while(v < jSONArray0.length()) {
                DrivePath drivePath0 = new DrivePath();
                JSONObject jSONObject2 = jSONArray0.optJSONObject(v);
                if(jSONObject2 == null) {
                label_61:
                    jSONArray3 = jSONArray0;
                }
                else {
                    drivePath0.setDistance(q.k(q.a(jSONObject2, "distance")));
                    drivePath0.setDuration(q.m(q.a(jSONObject2, "duration")));
                    drivePath0.setStrategy(q.a(jSONObject2, "strategy"));
                    drivePath0.setTolls(q.k(q.a(jSONObject2, "tolls")));
                    drivePath0.setTollDistance(q.k(q.a(jSONObject2, "toll_distance")));
                    drivePath0.setTotalTrafficlights(q.j(q.a(jSONObject2, "traffic_lights")));
                    drivePath0.setRestriction(q.j(q.a(jSONObject2, "restriction")));
                    JSONArray jSONArray1 = jSONObject2.optJSONArray("steps");
                    if(jSONArray1 == null) {
                        goto label_61;
                    }
                    ArrayList arrayList1 = new ArrayList();
                    int v1 = 0;
                    while(v1 < jSONArray1.length()) {
                        DriveStep driveStep0 = new DriveStep();
                        JSONObject jSONObject3 = jSONArray1.optJSONObject(v1);
                        if(jSONObject3 == null) {
                            jSONArray2 = jSONArray0;
                        }
                        else {
                            jSONArray2 = jSONArray0;
                            driveStep0.setInstruction(q.a(jSONObject3, "instruction"));
                            driveStep0.setOrientation(q.a(jSONObject3, "orientation"));
                            driveStep0.setRoad(q.a(jSONObject3, "road"));
                            driveStep0.setDistance(q.k(q.a(jSONObject3, "distance")));
                            driveStep0.setTolls(q.k(q.a(jSONObject3, "tolls")));
                            driveStep0.setTollDistance(q.k(q.a(jSONObject3, "toll_distance")));
                            driveStep0.setTollRoad(q.a(jSONObject3, "toll_road"));
                            driveStep0.setDuration(q.k(q.a(jSONObject3, "duration")));
                            driveStep0.setPolyline(q.c(jSONObject3, "polyline"));
                            driveStep0.setAction(q.a(jSONObject3, "action"));
                            driveStep0.setAssistantAction(q.a(jSONObject3, "assistant_action"));
                            q.a(driveStep0, jSONObject3);
                            q.b(driveStep0, jSONObject3);
                            arrayList1.add(driveStep0);
                        }
                        ++v1;
                        jSONArray0 = jSONArray2;
                    }
                    jSONArray3 = jSONArray0;
                    drivePath0.setSteps(arrayList1);
                    arrayList0.add(drivePath0);
                }
                ++v;
                jSONArray0 = jSONArray3;
            }
            driveRouteResult0.setPaths(arrayList0);
            return driveRouteResult0;
        }
        catch(JSONException jSONException0) {
            j.a(jSONException0, "JSONHelper", "parseDriveRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
        catch(Throwable throwable0) {
            j.a(throwable0, "JSONHelper", "parseDriveRouteThrowable");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList b(JSONObject jSONObject0) throws JSONException {
    }

    private static void b(DriveStep driveStep0, JSONObject jSONObject0) throws AMapException {
    }

    private static void b(TruckStep truckStep0, JSONObject jSONObject0) throws AMapException {
    }

    public static void b(JSONArray jSONArray0, RegeocodeAddress regeocodeAddress0) throws JSONException {
    }

    public static WalkRouteResult c(String s) throws AMapException {
    }

    public static ArrayList c(JSONObject jSONObject0) throws JSONException {
    }

    public static ArrayList c(JSONObject jSONObject0, String s) throws JSONException {
    }

    public static void c(JSONArray jSONArray0, RegeocodeAddress regeocodeAddress0) throws JSONException {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < jSONArray0.length(); ++v) {
            AoiItem aoiItem0 = new AoiItem();
            JSONObject jSONObject0 = jSONArray0.optJSONObject(v);
            if(jSONObject0 != null) {
                aoiItem0.setId(q.a(jSONObject0, "id"));
                aoiItem0.setName(q.a(jSONObject0, "name"));
                aoiItem0.setAdcode(q.a(jSONObject0, "adcode"));
                aoiItem0.setLocation(q.b(jSONObject0, "location"));
                aoiItem0.setArea(Float.valueOf(q.k(q.a(jSONObject0, "area"))));
                arrayList0.add(aoiItem0);
            }
        }
        regeocodeAddress0.setAois(arrayList0);
    }

    public static PoiItem d(JSONObject jSONObject0) throws JSONException {
        PoiItem poiItem0 = new PoiItem(q.a(jSONObject0, "id"), q.b(jSONObject0, "location"), q.a(jSONObject0, "name"), q.a(jSONObject0, "address"));
        poiItem0.setAdCode(q.a(jSONObject0, "adcode"));
        poiItem0.setProvinceName(q.a(jSONObject0, "pname"));
        poiItem0.setCityName(q.a(jSONObject0, "cityname"));
        poiItem0.setAdName(q.a(jSONObject0, "adname"));
        poiItem0.setCityCode(q.a(jSONObject0, "citycode"));
        poiItem0.setProvinceCode(q.a(jSONObject0, "pcode"));
        poiItem0.setDirection(q.a(jSONObject0, "direction"));
        if(jSONObject0.has("distance")) {
            String s = q.a(jSONObject0, "distance");
            if(!q.i(s)) {
                try {
                    poiItem0.setDistance(((int)Float.parseFloat(s)));
                }
                catch(NumberFormatException numberFormatException0) {
                    j.a(numberFormatException0, "JSONHelper", "parseBasePoi");
                }
                catch(Exception exception0) {
                    j.a(exception0, "JSONHelper", "parseBasePoi");
                }
            }
        }
        poiItem0.setTel(q.a(jSONObject0, "tel"));
        poiItem0.setTypeDes(q.a(jSONObject0, "type"));
        poiItem0.setEnter(q.b(jSONObject0, "entr_location"));
        poiItem0.setExit(q.b(jSONObject0, "exit_location"));
        poiItem0.setWebsite(q.a(jSONObject0, "website"));
        poiItem0.setPostcode(q.a(jSONObject0, "postcode"));
        poiItem0.setBusinessArea(q.a(jSONObject0, "business_area"));
        poiItem0.setEmail(q.a(jSONObject0, "email"));
        if(q.h(q.a(jSONObject0, "indoor_map"))) {
            poiItem0.setIndoorMap(false);
        }
        else {
            poiItem0.setIndoorMap(true);
        }
        poiItem0.setParkingType(q.a(jSONObject0, "parking_type"));
        ArrayList arrayList0 = new ArrayList();
        if(jSONObject0.has("children")) {
            JSONArray jSONArray0 = jSONObject0.optJSONArray("children");
            if(jSONArray0 != null) {
                for(int v = 0; v < jSONArray0.length(); ++v) {
                    JSONObject jSONObject1 = jSONArray0.optJSONObject(v);
                    if(jSONObject1 != null) {
                        arrayList0.add(q.x(jSONObject1));
                    }
                }
            }
            poiItem0.setSubPois(arrayList0);
        }
        poiItem0.setIndoorDate(q.d(jSONObject0, "indoor_data"));
        poiItem0.setPoiExtension(q.e(jSONObject0, "biz_ext"));
        poiItem0.setTypeCode(q.a(jSONObject0, "typecode"));
        poiItem0.setShopID(q.a(jSONObject0, "shopid"));
        q.a(poiItem0, jSONObject0);
        return poiItem0;
    }

    private static IndoorData d(JSONObject jSONObject0, String s) throws JSONException {
    }

    public static LocalWeatherLive d(String s) throws AMapException {
    }

    private static PoiItemExtension e(JSONObject jSONObject0, String s) throws JSONException {
    }

    public static LocalWeatherForecast e(String s) throws AMapException {
    }

    public static ArrayList e(JSONObject jSONObject0) throws JSONException {
    }

    public static BusStationItem f(JSONObject jSONObject0) throws JSONException {
    }

    public static ArrayList f(String s) {
        ArrayList arrayList0 = new ArrayList();
        String[] arr_s = s.split(";");
        for(int v = 0; v < arr_s.length; ++v) {
            arrayList0.add(q.g(arr_s[v]));
        }
        return arrayList0;
    }

    public static BusStationItem g(JSONObject jSONObject0) throws JSONException {
        BusStationItem busStationItem0 = new BusStationItem();
        busStationItem0.setBusStationId(q.a(jSONObject0, "id"));
        busStationItem0.setLatLonPoint(q.b(jSONObject0, "location"));
        busStationItem0.setBusStationName(q.a(jSONObject0, "name"));
        return busStationItem0;
    }

    public static LatLonPoint g(String s) {
    }

    public static BusLineItem h(JSONObject jSONObject0) throws JSONException {
    }

    public static boolean h(String s) {
    }

    public static ArrayList i(JSONObject jSONObject0) throws JSONException {
    }

    public static boolean i(String s) {
    }

    public static int j(String s) {
    }

    public static BusLineItem j(JSONObject jSONObject0) throws JSONException {
    }

    public static float k(String s) {
    }

    public static DistrictItem k(JSONObject jSONObject0) throws JSONException {
        DistrictItem districtItem0 = new DistrictItem();
        districtItem0.setCitycode(q.a(jSONObject0, "citycode"));
        districtItem0.setAdcode(q.a(jSONObject0, "adcode"));
        districtItem0.setName(q.a(jSONObject0, "name"));
        districtItem0.setLevel(q.a(jSONObject0, "level"));
        districtItem0.setCenter(q.b(jSONObject0, "center"));
        if(jSONObject0.has("polyline")) {
            String s = jSONObject0.optString("polyline");
            if(s != null && s.length() > 0) {
                districtItem0.setDistrictBoundary(s.split("\\|"));
            }
        }
        q.a(jSONObject0.optJSONArray("districts"), new ArrayList(), districtItem0);
        return districtItem0;
    }

    public static double l(String s) {
    }

    public static ArrayList l(JSONObject jSONObject0) throws JSONException {
    }

    public static long m(String s) {
        if(s != null && !s.equals("") && !s.equals("[]")) {
            try {
                return Long.parseLong(s);
            }
            catch(NumberFormatException numberFormatException0) {
                j.a(numberFormatException0, "JSONHelper", "str2long");
            }
        }
        return 0L;
    }

    public static ArrayList m(JSONObject jSONObject0) throws JSONException {
    }

    public static List n(JSONObject jSONObject0) throws JSONException {
    }

    public static boolean n(String s) {
    }

    public static BusStep o(JSONObject jSONObject0) throws JSONException {
    }

    public static RideRouteResult o(String s) throws AMapException {
    }

    public static RouteBusWalkItem p(JSONObject jSONObject0) throws JSONException {
    }

    public static TrafficStatusResult p(String s) throws AMapException {
    }

    public static DistanceResult q(String s) throws AMapException {
    }

    public static List q(JSONObject jSONObject0) throws JSONException {
        List list0 = new ArrayList();
        if(jSONObject0 == null) {
            return list0;
        }
        JSONArray jSONArray0 = jSONObject0.optJSONArray("buslines");
        if(jSONArray0 == null) {
            return list0;
        }
        for(int v = 0; v < jSONArray0.length(); ++v) {
            JSONObject jSONObject1 = jSONArray0.optJSONObject(v);
            if(jSONObject1 != null) {
                list0.add(q.t(jSONObject1));
            }
        }
        return list0;
    }

    public static Doorway r(JSONObject jSONObject0) throws JSONException {
    }

    public static TruckRouteRestult r(String s) throws AMapException {
        try {
            JSONObject jSONObject0 = new JSONObject(s);
            if(!jSONObject0.has("data")) {
                return null;
            }
            TruckRouteRestult truckRouteRestult0 = new TruckRouteRestult();
            JSONObject jSONObject1 = jSONObject0.optJSONObject("data").optJSONObject("route");
            truckRouteRestult0.setStartPos(q.b(jSONObject1, "origin"));
            truckRouteRestult0.setTargetPos(q.b(jSONObject1, "destination"));
            if(!jSONObject1.has("paths")) {
                return truckRouteRestult0;
            }
            JSONArray jSONArray0 = jSONObject1.optJSONArray("paths");
            if(jSONArray0 == null) {
                return truckRouteRestult0;
            }
            ArrayList arrayList0 = new ArrayList();
            int v = jSONArray0.length();
            for(int v1 = 0; v1 < v; ++v1) {
                TruckPath truckPath0 = new TruckPath();
                JSONObject jSONObject2 = jSONArray0.getJSONObject(v1);
                truckPath0.setDistance(q.k(q.a(jSONObject2, "distance")));
                truckPath0.setDuration(q.m(q.a(jSONObject2, "duration")));
                truckPath0.setStrategy(q.a(jSONObject2, "strategy"));
                truckPath0.setTolls(q.k(q.a(jSONObject2, "tolls")));
                truckPath0.setTollDistance(q.k(q.a(jSONObject2, "toll_distance")));
                truckPath0.setTotalTrafficlights(q.j(q.a(jSONObject2, "traffic_lights")));
                truckPath0.setRestriction(q.j(q.a(jSONObject2, "restriction")));
                JSONArray jSONArray1 = jSONObject2.optJSONArray("steps");
                if(jSONArray1 != null) {
                    ArrayList arrayList1 = new ArrayList();
                    for(int v2 = 0; v2 < jSONArray1.length(); ++v2) {
                        TruckStep truckStep0 = new TruckStep();
                        JSONObject jSONObject3 = jSONArray1.optJSONObject(v2);
                        if(jSONObject3 != null) {
                            truckStep0.setInstruction(q.a(jSONObject3, "instruction"));
                            truckStep0.setOrientation(q.a(jSONObject3, "orientation"));
                            truckStep0.setRoad(q.a(jSONObject3, "road"));
                            truckStep0.setDistance(q.k(q.a(jSONObject3, "distance")));
                            truckStep0.setTolls(q.k(q.a(jSONObject3, "tolls")));
                            truckStep0.setTollDistance(q.k(q.a(jSONObject3, "toll_distance")));
                            truckStep0.setTollRoad(q.a(jSONObject3, "toll_road"));
                            truckStep0.setDuration(q.k(q.a(jSONObject3, "duration")));
                            truckStep0.setPolyline(q.c(jSONObject3, "polyline"));
                            truckStep0.setAction(q.a(jSONObject3, "action"));
                            truckStep0.setAssistantAction(q.a(jSONObject3, "assistant_action"));
                            q.a(truckStep0, jSONObject3);
                            q.b(truckStep0, jSONObject3);
                            arrayList1.add(truckStep0);
                        }
                    }
                    truckPath0.setSteps(arrayList1);
                    arrayList0.add(truckPath0);
                }
            }
            truckRouteRestult0.setPaths(arrayList0);
            return truckRouteRestult0;
        }
        catch(JSONException jSONException0) {
            j.a(jSONException0, "JSONHelper", "parseTruckRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static DriveRoutePlanResult s(String s) throws AMapException {
    }

    public static WalkStep s(JSONObject jSONObject0) throws JSONException {
    }

    public static RouteBusLineItem t(JSONObject jSONObject0) throws JSONException {
        if(jSONObject0 == null) {
            return null;
        }
        RouteBusLineItem routeBusLineItem0 = new RouteBusLineItem();
        routeBusLineItem0.setDepartureBusStation(q.v(jSONObject0.optJSONObject("departure_stop")));
        routeBusLineItem0.setArrivalBusStation(q.v(jSONObject0.optJSONObject("arrival_stop")));
        routeBusLineItem0.setBusLineName(q.a(jSONObject0, "name"));
        routeBusLineItem0.setBusLineId(q.a(jSONObject0, "id"));
        routeBusLineItem0.setBusLineType(q.a(jSONObject0, "type"));
        routeBusLineItem0.setDistance(q.k(q.a(jSONObject0, "distance")));
        routeBusLineItem0.setDuration(q.k(q.a(jSONObject0, "duration")));
        routeBusLineItem0.setPolyline(q.c(jSONObject0, "polyline"));
        routeBusLineItem0.setFirstBusTime(j.c(q.a(jSONObject0, "start_time")));
        routeBusLineItem0.setLastBusTime(j.c(q.a(jSONObject0, "end_time")));
        routeBusLineItem0.setPassStationNum(q.j(q.a(jSONObject0, "via_num")));
        routeBusLineItem0.setPassStations(q.u(jSONObject0));
        return routeBusLineItem0;
    }

    private static boolean t(String s) {
    }

    public static List u(JSONObject jSONObject0) throws JSONException {
    }

    public static BusStationItem v(JSONObject jSONObject0) throws JSONException {
        BusStationItem busStationItem0 = new BusStationItem();
        busStationItem0.setBusStationName(q.a(jSONObject0, "name"));
        busStationItem0.setBusStationId(q.a(jSONObject0, "id"));
        busStationItem0.setLatLonPoint(q.b(jSONObject0, "location"));
        return busStationItem0;
    }

    public static ArrayList w(JSONObject jSONObject0) throws JSONException {
    }

    private static SubPoiItem x(JSONObject jSONObject0) throws JSONException {
    }

    private static RouteRailwayItem y(JSONObject jSONObject0) throws JSONException {
        RouteRailwayItem routeRailwayItem0 = null;
        if(jSONObject0 == null) {
            return null;
        }
        if((jSONObject0.has("id")) && (jSONObject0.has("name"))) {
            routeRailwayItem0 = new RouteRailwayItem();
            routeRailwayItem0.setID(q.a(jSONObject0, "id"));
            routeRailwayItem0.setName(q.a(jSONObject0, "name"));
            routeRailwayItem0.setTime(q.a(jSONObject0, "time"));
            routeRailwayItem0.setTrip(q.a(jSONObject0, "trip"));
            routeRailwayItem0.setDistance(q.k(q.a(jSONObject0, "distance")));
            routeRailwayItem0.setType(q.a(jSONObject0, "type"));
            routeRailwayItem0.setDeparturestop(q.z(jSONObject0.optJSONObject("departure_stop")));
            routeRailwayItem0.setArrivalstop(q.z(jSONObject0.optJSONObject("arrival_stop")));
            routeRailwayItem0.setViastops(q.A(jSONObject0));
            routeRailwayItem0.setAlters(q.B(jSONObject0));
            routeRailwayItem0.setSpaces(q.C(jSONObject0));
        }
        return routeRailwayItem0;
    }

    private static RailwayStationItem z(JSONObject jSONObject0) throws JSONException {
    }
}

