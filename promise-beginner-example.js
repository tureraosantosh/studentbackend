// Example 1: Promise.resolve
const promise1 = Promise.resolve("Tea is ready!");
promise1.then(result => {
  console.log("Resolved:", result); // Output: Resolved: Tea is ready!
});

// Example 2: Promise.reject
const promise2 = Promise.reject("No tea leaves left!");
promise2
  .then(result => {
    console.log("Resolved:", result);
  })
  .catch(error => {
    console.log("Rejected:", error); // Output: Rejected: No tea leaves left!
  });

// Example 3: Chaining Promises
const promise3 = new Promise((resolve, reject) => {
  setTimeout(() => {
    resolve("Step 1: Boil water");
  }, 500);
});

promise3
  .then(result => {
    console.log(result);
    return "Step 2: Add tea leaves";
  })
  .then(result => {
    console.log(result);
    return "Step 3: Serve tea";
  })
  .then(result => {
    console.log(result);
  }); 