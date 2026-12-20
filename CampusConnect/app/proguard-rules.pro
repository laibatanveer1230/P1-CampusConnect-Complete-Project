
# CampusConnect ProGuard Rules

# Keep application model classes
-keep class com.example.campusconnect.Department { *; }

# Keep application activities
-keep class com.example.campusconnect.MainActivity { *; }
-keep class com.example.campusconnect.DepartmentDetailActivity { *; }

# Keep application fragments
-keep class com.example.campusconnect.HomeFragment { *; }
-keep class com.example.campusconnect.DepartmentsFragment { *; }
-keep class com.example.campusconnect.ContactFragment { *; }
