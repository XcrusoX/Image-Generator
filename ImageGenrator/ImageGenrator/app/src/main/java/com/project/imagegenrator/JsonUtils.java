package com.project.imagegenrator;


import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class JsonUtils {


    ArrayList<String> ParseJsonAndReturnUrlList(String json) throws JSONException {
        JSONObject jsonObject = new JSONObject(json);
        JSONArray dataArray = jsonObject.getJSONArray("data");
        ArrayList<String> urlList = new ArrayList<>();
        for (int i = 0; i < dataArray.length(); i++) {
            JSONObject urljson = dataArray.getJSONObject(i);
            urlList.add(urljson.getString("url"));
        }

        return urlList;
    }


}
