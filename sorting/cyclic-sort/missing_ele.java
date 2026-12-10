public class missing_ele {
	public void swap(int[] arr, int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}

	int missingNum(int arr[]) {
		int n = arr.length + 1;
		int i = 0;
		while (i < arr.length) {
			if (arr[i] == n || arr[i] == i + 1) {
				i++;
			} else {
				swap(arr, i, arr[i] - 1);
			}
		}
		for (i = 0; i < arr.length; i++) {
			if (arr[i] != i + 1)
				return i + 1;
		}

		return n;
	}

	public static void main(String[] args) {

	}
}
