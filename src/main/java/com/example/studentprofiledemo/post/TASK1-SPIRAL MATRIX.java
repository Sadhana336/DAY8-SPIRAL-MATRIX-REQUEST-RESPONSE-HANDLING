package com.example.studentprofiledemo.post;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class TASK1-SPIRAL MATRIX {
    @PostMapping("/students")//similar to @getmapping,here we use @postmapping
    public UserProfile addStudent(@RequestBody UserProfile student)//in postman,for post operation we put our code inside body so that here we use @RequestBody
    {
        return student;
    }
    @PostMapping("/spiral")
    // Similar to @GetMapping, here we use @PostMapping

    public List<Integer> spiralOrder(@RequestBody int[][] matrix)
    // Matrix is sent in Postman Body, so we use @RequestBody
    {
        List<Integer> result = new ArrayList<>();
        // Stores spiral order elements

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        // Matrix boundaries

        while (top <= bottom && left <= right) {

            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            // Left → Right

            top++;

            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            // Top → Bottom

            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                // Right → Left

                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                // Bottom → Top

                left++;
            }
        }

        return result;
        // Returns spiral order as JSON
    }
}


