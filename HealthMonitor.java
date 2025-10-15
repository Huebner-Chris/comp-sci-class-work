/**
* Health Monitor has students implement 1D arrays as a way to store and analyze a patient's health metrics. 
* The overall goal is to determine whether the patient is healthy by calculating their Health Score,
* and comparing it to predetermined ranges. 
* Write the HealthMonitor program inside the main method as per the assignment description. 
*
* Input Format: 
* | Age | Sleep Duration | Quality of Sleep | Physical Activity Level | Stress Level | Heart Rate | Daily Steps | Sex | BMI | BP | Sleep Disorder |
*
* Compilation: javac healthMonitor.java
* Execution: java healthMonitor <input metrics>
*
* @author Isha Gajera
* @author Anna Lu
*/
  public class HealthMonitor {
    public static void main(String[] args) {
        double[] data = new double[7];
        char[] c = new char[4];

        for (int i = 0; i < 7; i++) {
            data[i] = Double.parseDouble(args[i]);
        }

        for (int i = 0; i < 4; i++) {
            c[i] = args[i + 7].charAt(0);
        }

        double t = 0;

        t += ((100 - data[0]) / 10.0) * 0.10;
        t += (data[1] % 8) * 0.10;
        t += data[2] * 0.10;
        t += (data[3] / 10.0) * 0.10;
        t += (10 - data[4]) * 0.10;

        if (data[5] >= 60 && data[5] <= 100)
            t += 10.0 * 0.10;
        else if (data[5] < 60)
            t += 7.0 * 0.10;
        else
            t += 5.0 * 0.10;

        t += ((data[6] / 8000.0) * 10) * 0.05;

        if (c[1] == 'N')
            t += 10.0 * 0.15;
        else if (c[1] == 'O')
            t += 7.0 * 0.15;
        else if (c[1] == 'U')
            t += 5.0 * 0.15;
        else if (c[1] == 'B')
            t += 3.0 * 0.15;

        if (c[2] == 'N')
            t += 10.0 * 0.10;
        else if (c[2] == 'E')
            t += 7.0 * 0.10;
        else if (c[2] == 'O')
            t += 5.0 * 0.10;
        else if (c[2] == 'H')
            t += 3.0 * 0.10;

        if (c[3] == 'N')
            t += 10.0 * 0.10;
        else if (c[3] == 'A')
            t += 5.0 * 0.10;
        else if (c[3] == 'I')
            t += 3.0 * 0.10;

        String status = "";
        if (c[0] == 'M') {
            if (t > 7.5) status = "healthy";
            else if (t >= 6.5) status = "average";
            else status = "unhealthy";
        } else if (c[0] == 'F') {
            if (t > 7.0) status = "healthy";
            else if (t >= 6.0) status = "average";
            else status = "unhealthy";
        }

        System.out.println("Patient’s health score of " + t + " is " + status + ".");
    }
}
