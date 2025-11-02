package com.example.androidlabs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Scanner;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private final ArrayList<JSONObject> people = new ArrayList<>();
    private PeopleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listView);

        adapter = new PeopleAdapter(this, people);
        listView.setAdapter(adapter);

        // Fetch from SWAPI
        new FetchPeople().execute();

        // Item click: phone vs tablet behavior
        listView.setOnItemClickListener((parent, view, position, id) -> {
            JSONObject p = people.get(position);

            Bundle b = new Bundle();
            b.putString("name", p.optString("name"));
            b.putString("height", p.optString("height"));
            b.putString("mass", p.optString("mass"));
            b.putString("gender", p.optString("gender"));
            b.putString("birth_year", p.optString("birth_year"));

            View container = findViewById(R.id.fragment_container);
            if (container == null) {
                // Phone → new activity
                Intent i = new Intent(MainActivity.this, EmptyActivity.class);
                i.putExtras(b);
                startActivity(i);
            } else {
                // Tablet → show fragment on the right
                DetailsFragment df = new DetailsFragment();
                df.setArguments(b);
                FragmentTransaction tx = getSupportFragmentManager().beginTransaction();
                tx.replace(R.id.fragment_container, df).commit();
            }
        });
    }

    /** Adapter for the ListView (names only) */
    static class PeopleAdapter extends BaseAdapter {
        private final Context ctx;
        private final ArrayList<JSONObject> data;

        PeopleAdapter(Context c, ArrayList<JSONObject> d) { ctx = c; data = d; }

        @Override public int getCount() { return data.size(); }
        @Override public Object getItem(int i) { return data.get(i); }
        @Override public long getItemId(int i) { return i; }

        @Override
        public View getView(int i, View convertView, ViewGroup parent) {
            TextView tv = (convertView instanceof TextView) ? (TextView) convertView : new TextView(ctx);
            tv.setPadding(24, 24, 24, 24);
            tv.setTextSize(18);
            tv.setText(data.get(i).optString("name"));
            return tv;
        }
    }

    /** AsyncTask: fetch SWAPI people list */
    class FetchPeople extends AsyncTask<Void, Void, JSONArray> {
        @Override
        protected JSONArray doInBackground(Void... voids) {
            try {
                URL u = new URL("https://swapi.dev/api/people/?format=json");
                HttpURLConnection c = (HttpURLConnection) u.openConnection();
                c.setConnectTimeout(10000);
                c.setReadTimeout(10000);
                c.connect();
                try (Scanner sc = new Scanner(c.getInputStream()).useDelimiter("\\A")) {
                    String text = sc.hasNext() ? sc.next() : "";
                    JSONObject root = new JSONObject(text);
                    return root.getJSONArray("results");
                }
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(JSONArray arr) {
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    people.add(arr.optJSONObject(i));
                }
                adapter.notifyDataSetChanged();
            }
        }
    }
}

