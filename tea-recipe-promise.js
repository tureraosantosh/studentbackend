function step1(isSuccess) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (isSuccess) {
        console.log("Step 1: Boil water.");
        resolve(); // Success
      } else {
        reject("Step 1 failed: No water left!");
      }
    }, 500);
  });
}

function step2() {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      console.log("Step 2: Add tea leaves to the boiling water.");
      reject("Step 2 failed: No tea leaves left!"); // Success
    }, 500);
  });
}

function step3() {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      // Simulate a failure (e.g., no tea leaves left)
      reject("Step 3 failed: No tea leaves left!");
    }, 500);
  });
}

function step4() {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      console.log("Step 4: Add sugar and milk.");
      resolve();
    }, 500);
  });
}

function step5() {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      console.log("Step 5: Strain the tea into a cup.");
      resolve();
    }, 500);
  });
}

function step6() {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      console.log("Step 6: Serve hot.");
      resolve();
    }, 500);
  });
}

// Chain the steps, with .catch to handle any rejection
step1(true)
  .then(step2)
  .then(step3)
  .then(step4)
  .then(step5)
  .then(step6)
  .catch(error => {
    console.log("Promise rejected:", error);
  }); 