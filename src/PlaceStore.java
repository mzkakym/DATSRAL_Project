public class PlaceStore {
    private Place[] places = new Place[10];
    private int count = 0;

    public boolean add(Place place) {
        if (indexOf(place.getName()) != -1) {
            return false;
        }
        if (count == places.length) {
            grow();
        }
        places[count] = place;
        count++;
        return true;
    }

    private void grow() {
        Place[] bigger = new Place[places.length * 2];
        for (int i = 0; i < count; i++) {
            bigger[i] = places[i];
        }
        places = bigger;
    }

    // Linear search by name
    public int indexOf(String name) {
        if (name == null) {
            return -1;
        }
        String target = name.trim();
        for (int i = 0; i < count; i++) {
            if (places[i].getName().equalsIgnoreCase(target)) {
                return i;
            }
        }
        return -1;
    }

    public Place find(String name) {
        int index = indexOf(name);
        if (index == -1) {
            return null;
        }
        return places[index];
    }

    // Returns a copy of the places sorted A to Z
    public Place[] sortedCopy() {
        Place[] copy = new Place[count];
        for (int i = 0; i < count; i++) {
            copy[i] = places[i];
        }
        for (int i = 1; i < copy.length; i++) {
            Place key = copy[i];
            int j = i - 1;
            while (j >= 0 && copy[j].getName()
                    .compareToIgnoreCase(key.getName()) > 0) {
                copy[j + 1] = copy[j];
                j--;
            }
            copy[j + 1] = key;
        }
        return copy;
    }

    public Place get(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + ", size " + count);
        }
        return places[index];
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void printAll() {
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + places[i]);
        }
    }

    public void printSorted() {
        Place[] sorted = sortedCopy();
        for (int i = 0; i < sorted.length; i++) {
            System.out.println((i + 1) + ". " + sorted[i]);
        }
    }
}
