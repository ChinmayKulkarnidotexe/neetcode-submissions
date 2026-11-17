class Solution {
    public List<Integer> getRow(int rowIndex) {
        if (rowIndex == 0) return new ArrayList<>(Arrays.asList(1));
        List<Integer> curr = new ArrayList<>();
        curr.add(1);
        curr.add(1);

        for (int i = 0; i < rowIndex - 1; i++) {
            List<Integer> temp = new ArrayList<>();
            temp.add(1);
            for (int j = 0; j < curr.size() - 1; j++) {
                temp.add(curr.get(j) + curr.get(j + 1));
            }
            temp.add(1);
            curr.clear();
            curr.addAll(temp);
        }
        return curr;
    }
}