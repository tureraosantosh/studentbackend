// Simple Promise Example: Check Voting Eligibility by Age

function checkVotingEligibility(age) {
  return new Promise((resolve, reject) => {
    if (age >= 18) {
      resolve("Success: You are eligible for voting.");
    } else {
      reject("Sorry, you are not eligible for voting.");
    }
  });
}

// Test the function with different ages
const testAge = 20; // Change this value to test different cases

checkVotingEligibility(testAge)
  .then(message => {
    console.log(message); // Success case
  })
  .catch(error => {
    console.log(error); // Failure case
  });

// Try with an ineligible age
const anotherAge = 15;
checkVotingEligibility(anotherAge)
  .then(message => {
    console.log(message);
  })
  .catch(error => {
    console.log(error);
  });

// Output:
// Success: You are eligible for voting.
// Sorry, you are not eligible for voting. 