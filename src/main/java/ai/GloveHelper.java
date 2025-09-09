package ai;

import java.io.*;
import java.util.*;

public class GloveHelper {
    private final Map<String, float[]> vectors = new HashMap<>();
    private final int dim;

    public GloveHelper(String path) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;
        int d = -1;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(" ");
            String word = parts[0];
            int size = parts.length - 1;
            if (d == -1) d = size;
            float[] vec = new float[size];
            for (int i = 0; i < size; i++) vec[i] = Float.parseFloat(parts[i+1]);
            vectors.put(word, vec);
        }
        this.dim = d;
        System.out.println("Loaded " + vectors.size() + " words, dim=" + dim);
    }

    private float[] embed(String text) {
        String[] toks = text.toLowerCase().split("\\s+");
        float[] sum = new float[dim];
        int count = 0;
        for (String t : toks) {
            float[] v = vectors.get(t);
            if (v != null) {
                for (int i=0; i<dim; i++) sum[i]+=v[i];
                count++;
            }
        }
        if (count==0) return null;
        for (int i=0; i<dim; i++) sum[i]/=count;
        return sum;
    }

    public double similarity(String a, String b) {
        float[] va = embed(a);
        float[] vb = embed(b);
        if (va==null || vb==null) return 0.0;
        double dot=0, na=0, nb=0;
        for (int i=0; i<dim; i++) {
            dot+=va[i]*vb[i]; na+=va[i]*va[i]; nb+=vb[i]*vb[i];
        }
        return dot / (Math.sqrt(na)*Math.sqrt(nb));
    }
}
