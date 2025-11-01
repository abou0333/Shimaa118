public class MainActivity extends AppCompatActivity {

    private ImageView catImage;
    private ProgressBar progressBar;
    private CatImages task;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        catImage = findViewById(R.id.catImage);
        progressBar = findViewById(R.id.progressBar);

        task = new CatImages();
        task.execute(); // start the infinite slideshow
    }

    // Inner AsyncTask: String=Params, Integer=Progress, String=Result (unused)
    private class CatImages extends AsyncTask<String, Integer, String> {

        private Bitmap currentBitmap;   // holds the image to show
        private boolean newImageReady;  // flag to update ImageView on UI thread

        @Override
        protected String doInBackground(String... params) {
            while (true) {
                try {
                    // 1) Fetch JSON (id + url)
                    URL jsonUrl = new URL("https://cataas.com/cat?json=true");
                    HttpURLConnection conn = (HttpURLConnection) jsonUrl.openConnection();
                    conn.setConnectTimeout(8000);
                    conn.setReadTimeout(8000);

                    InputStream in = conn.getInputStream();
                    String json = readAll(in);
                    conn.disconnect();

                    JSONObject obj = new JSONObject(json);
                    String id = obj.getString("id");
                    String relativeUrl = obj.getString("url"); // like /cat/xxx
                    String fileName = id + ".jpg";

                    // 2) Check cache
                    File outFile = new File(getFilesDir(), fileName);
                    if (outFile.exists()) {
                        // load from disk
                        currentBitmap = BitmapFactory.decodeFile(outFile.getAbsolutePath());
                        newImageReady = true;
                        publishProgress(-1); // trigger UI update
                    } else {
                        // 3) Download the image and save
                        URL imgUrl = new URL("https://cataas.com" + relativeUrl);
                        HttpURLConnection imgConn = (HttpURLConnection) imgUrl.openConnection();
                        imgConn.setConnectTimeout(8000);
                        imgConn.setReadTimeout(8000);

                        InputStream imgIn = imgConn.getInputStream();
                        // decode to bitmap
                        currentBitmap = BitmapFactory.decodeStream(imgIn);
                        imgConn.disconnect();

                        // save to internal storage
                        if (currentBitmap != null) {
                            FileOutputStream fos = new FileOutputStream(outFile);
                            currentBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fos);
                            fos.flush();
                            fos.close();
                        }
                        newImageReady = true;
                        publishProgress(-1); // trigger UI update
                    }

                    // 4) Show timer on progress bar (0..99), slight delay each tick
                    for (int i = 0; i < 100; i++) {
                        publishProgress(i);
                        Thread.sleep(30); // ≈3 seconds total; adjust as you like
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    // small backoff to avoid tight error loop
                    try { Thread.sleep(500); } catch (InterruptedException ignored) {}
                }
            }
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            int v = values[0];

            if (v == -1 && newImageReady && currentBitmap != null) {
                // update ImageView when a new image is ready
                catImage.setImageBitmap(currentBitmap);
                newImageReady = false;
                // reset progress bar for new image
                progressBar.setProgress(0);
                return;
            }

            if (v >= 0) {
                progressBar.setProgress(v);
            }
        }

        private String readAll(InputStream in) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(in));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            return sb.toString();
        }
    }
}
