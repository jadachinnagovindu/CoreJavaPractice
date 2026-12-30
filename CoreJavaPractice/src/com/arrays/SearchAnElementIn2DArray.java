package com.arrays;

public class SearchAnElementIn2DArray {

	public static void main(String[] args) {
		int arr[][] = {
			    {10, 20, 30},
			    {40, 50, 60},
			    {70, 80, 90}
			};

			int search = 50;
			for(int i=0;i<arr.length;i++)
			{
				for(int j=0;j<arr.length;j++)
				{
					if(arr[i][j]==search)
					{
						System.out.println("Search element in 2d Array : "+"["+i+" "+j+"] "+ search);
					}
				}
			}

	}

}
