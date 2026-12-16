package Race;

public class Track {//

        private int finishedRacers = 0;

        public synchronized void finish(int racerId) {
            finishedRacers++;
            System.out.println("Runner " + racerId + " finished "
                    + finishedRacers + getSuffix(finishedRacers));
        }

        private String getSuffix(int place) {
            switch (place) {
                case 1:  return "st";
                case 2:  return "nd";
                case 3:  return "rd";
                default: return "th";
            }
        }
    }

