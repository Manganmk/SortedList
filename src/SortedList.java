import java.util.ArrayList;

public class SortedList
{
    private ArrayList<String> list = new ArrayList<>();
    private ArrayList<String> lastSteps = new ArrayList<>();

    public int add(String item)
    {
        int position = binarySearch(item);
        list.add(position, item);
        return position;
    }

    public int binarySearch(String target)
    {
        lastSteps.clear();
        int low = 0;
        int high = list.size() - 1;

        while (low <= high)
        {
            int mid = (low + high) / 2;
            String middleItem = list.get(mid);
            int compare = target.compareTo(middleItem);

            if (compare == 0)
            {
                lastSteps.add("low=" + low + " high=" + high + " mid=" + mid + " \"" + middleItem + "\" -> match!");
                return mid;
            }
            else if (compare < 0)
            {
                lastSteps.add("low=" + low + " high=" + high + " mid=" + mid + " \"" + middleItem + "\" -> go left");
                high = mid - 1;
            }
            else
            {
                lastSteps.add("low=" + low + " high=" + high + " mid=" + mid + " \"" + middleItem + "\" -> go right");
                low = mid + 1;
            }
        }

        return low;
    }

    public boolean contains(String target)
    {
        int position = binarySearch(target);
        return position < list.size() && list.get(position).equals(target);
    }

    public boolean remove(String target)
    {
        if (contains(target))
        {
            list.remove(binarySearch(target));
            return true;
        }
        return false;
    }

    public String get(int index)
    {
        return list.get(index);
    }

    public int size()
    {
        return list.size();
    }

    public boolean isEmpty()
    {
        return list.isEmpty();
    }

    public void clear()
    {
        list.clear();
        lastSteps.clear();
    }

    public ArrayList<String> getLastSteps()
    {
        return new ArrayList<>(lastSteps);
    }

    @Override
    public String toString()
    {
        return list.toString();
    }
}
