// Heart Text Plotter. Author: Amer Karim
public class Main {
static long[] fillj(long[] a, long v) { java.util.Arrays.fill(a, v); return a; }
static String heart(String msg, long w) {
  String o = "";
  long k = 0L;
  long n = msg.length();
  for (long r = 0L; r < 25L; r++) {
    for (long c = 0L; c < w; c++) {
      long u = ((((c * 2L) - w) * 150L)/w);
      long v = ((12L - r) * 12L);
      long f = ((((((u * u) + (v * v)) - 10000L) * (((u * u) + (v * v)) - 10000L)) * (((u * u) + (v * v)) - 10000L)) - (((((100L * u) * u) * v) * v) * v));
      if ((f <= 0L)) {
        o = (o + String.valueOf((char)((long)msg.charAt((int)((k%n))))));
        k = (k + 1L);
      } else {
        o = (o + " ");
      }
    }
    o = (o + String.valueOf((char)(10L)));
  }
  return o;
}
public static void main(String[] args) {
  System.out.println(heart("FOREVER YOURS", 60L));
}
}
