app.controller("RegisterController", function ($scope, $location, ApiService) {
  $scope.student = {};
  $scope.loading = false;
  $scope.message = "";

  $scope.register = function () {
    $scope.loading = true;
    $scope.message = "";

    ApiService.registerStudent($scope.student)

      .then(function (response) {
        console.log("Registration response:", response.data);
        var data = response.data;
        sessionStorage.setItem("studentName", data.name);
        $location.path("/dashboard");
      })

      .catch(function (error) {
        $scope.message = error.data?.message || "Registration failed.";
      })

      .finally(function () {
        $scope.loading = false;
      });
  };
});
