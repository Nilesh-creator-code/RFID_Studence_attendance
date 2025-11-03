# TODO: Implement Cascade Delete and Sequential Roll Numbers for Student Deletion

## Overview
- Ensure related AttendanceLog and DailyAttendanceSummary are deleted when a User (student) is deleted.
- Maintain unique user_id (already handled by IDENTITY).
- Implement sequential roll numbers that remain consecutive after deletion (e.g., 1, 2, 3...).

## Steps
1. **Verify Cascade Delete**: Confirmed that CascadeType.ALL in User.java handles deletion of related entities.
2. **Update UserRepository**: Added methods to find students ordered by roll number and find max roll number.
3. **Modify AdminServiceImpl.addStudent**: Auto-assign rollNumber sequentially (e.g., "001", "002").
4. **Modify AdminServiceImpl.deleteStudent**: After deletion, reassign rollNumbers to remaining students consecutively.
5. **Update StudentDTO**: Removed rollNumber field since it's now auto-assigned.
6. **Test Changes**: Compiled successfully, no errors.
