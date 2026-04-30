package com.example.ab_4;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.SwitchCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Objects;


public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private CharacterAdapter adapter;
    private ArrayList<Character> characterList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        adapter = new CharacterAdapter(this, characterList);
        listView.setAdapter(adapter);

        new FetchCharactersTask().execute();

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Character selectedCharacter = characterList.get(position);
            Bundle bundle = new Bundle();
            bundle.putSerializable("character", selectedCharacter);

            FrameLayout frameLayout = findViewById(R.id.details_container);
            if (frameLayout == null) { // Phone
                Intent intent = new Intent(this, EmptyActivity.class);
                intent.putExtras(bundle);
                startActivity(intent);
            } else { // Tablet
                DetailsFragment fragment = new DetailsFragment();
                fragment.setArguments(bundle);
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.details_container, fragment)
                        .commit();
            }
        });
    }

    private class FetchCharactersTask extends AsyncTask<Void, Void, String> {

        @Override
        protected String doInBackground(Void... voids) {
            try {
                URL url = new URL("https://swapi.dev/api/people/?format=json");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                InputStream inputStream = connection.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder result = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
                return result.toString();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(String response) {
            if (response != null) {
                try {
                    JSONArray results = new JSONObject(response).getJSONArray("results");
                    for (int i = 0; i < results.length(); i++) {
                        JSONObject characterObject = results.getJSONObject(i);
                        String name = characterObject.getString("name");
                        String height = characterObject.getString("height");
                        String mass = characterObject.getString("mass");
                        characterList.add(new Character(name, height, mass));
                    }
                    adapter.notifyDataSetChanged();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
