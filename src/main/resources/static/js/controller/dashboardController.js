app.controller("DashboardController", function ($scope, $location) {
  $scope.studentId = sessionStorage.getItem("studentId");
  $scope.studentName = sessionStorage.getItem("studentName");

  $scope.goToBooks = function () {
    $location.path("/books");
  };

  $scope.goToMyBooks = function () {
    $location.path("/my-books");
  };

  $scope.goToAdmin = function () {
    $location.path("/admin");
  };
});
