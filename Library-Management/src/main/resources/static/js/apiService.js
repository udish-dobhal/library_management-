app.factory("ApiService", function ($http) {
  var BASE_URL = "http://localhost:8080";

  return {
    // Student Registration
    registerStudent: function (student) {
      return $http.post(BASE_URL + "/student/register", student);
    },

    // Get All Books
    getBooks: function () {
      return $http.get(BASE_URL + "/books");
    },

    // Issue Book
    issueBook: function (bookId, studentId) {
      return $http.post(BASE_URL + "/books", {
        book_Id: bookId,
        student_Id: studentId,
      });
    },

    // My Books - backend endpoint still needs implementation
    getMyBooks: function (studentId) {
      return $http.get(BASE_URL + "/books/my-books/" + studentId);
    },

    // Admin: Add Book
    addBook: function (book) {
      book.b_AvailableCopies = book.b_Copies;

      return $http.post(BASE_URL + "/admin", book);
    },

    // Admin: Get All Books
    getAdminBooks: function () {
      return $http.get(BASE_URL + "/admin");
    },

    // Admin: Delete Book
    deleteBook: function (bookId) {
      return $http.delete(BASE_URL + "/admin/books/" + bookId);
    },

    // Admin: Update Book - backend endpoint still needs implementation
    updateBook: function (book) {
      return $http.put(BASE_URL + "/admin/books/" + book.b_Id, book);
    },

    // Admin: Get All Students
    getStudents: function () {
      return $http.get(BASE_URL + "/admin/students");
    },
  };
});
