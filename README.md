# Splitwise Expense Sharing Application

## Part 1: Core Java Problems (Pure LLD - No Database)

These require you to use HashMaps/Lists to store data and focus heavily on Object-Oriented Design.

### 1. The "Splitwise" Expense Sharing Application

**Asked by:** Flipkart, Swiggy, Cred  
**Time:** 90 Minutes

#### Problem Statement
Design an expense sharing application where users can add expenses and split them among other users. The app should allow:

#### Features
- **User Registration:** Add a user with a UserID, Name, Email, and Mobile Number.
- **Expense Addition:** Users can add expenses. The expense can be split in three ways:
  - **EQUAL:** Split equally among all selected users.
  - **EXACT:** Specify the exact amount each user owes.
  - **PERCENT:** Specify the percentage each user owes (must sum to 100%).
- **Show Balances:**
  - Show balances for a single user (e.g., "User A owes User B: 500").
  - Show balances for all users in the system.

#### Constraint
Do not use a database. Store everything in memory.