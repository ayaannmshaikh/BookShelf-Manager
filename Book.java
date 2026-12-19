class Book
{
    String name[];
    int point, max;
    Book(int cap)
    {
        max = cap;
        point = -1;
        name = new String[max];
    }
    void tell()
    {
        if(point == -1)
            System.out.println("SHELF EMPTY");
        else
            System.out.println(name[point]);
    }
    void add(String v)
    {
        if(point == max - 1)
            System.out.println("SHELF FULL");
        else
        {
            point++;
            name[point] = v;
        }
    }
    void display()
    {
        if(point == -1)
            System.out.println("SHELF EMPTY");
        else
        {
            for(int i = point; i >= 0; i--)
                System.out.println(name[i]);
        }
    }
}