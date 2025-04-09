class Matrix:
 
 def __init__(self, rows, cols):

  self.rows = rows

  self.cols = cols

  self.matrix = [[0 for _ in range(cols)] for _ in range(rows)]

 def set_element(self, row, col, value):

  self.matrix[row][col] = value

 def get_element(self, row, col):

  return self.matrix[row][col]

 def print_matrix(self):

  for row in self.matrix:

   print(row)