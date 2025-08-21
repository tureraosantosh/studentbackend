function waitAndLog(message) {
  return new Promise(resolve => {
    setTimeout(() => {
      console.log(message);
      resolve();
    }, 500);
  });
}

// Each step as a separate async function
async function step1() {
  await waitAndLog("Step 1: Boil water.");
}

async function step2() {
  await waitAndLog("Step 2: Add tea leaves to the boiling water.");
}

async function step3() {
  await waitAndLog("Step 3: Let it brew for 2 minutes.");
}

async function step4() {
  await waitAndLog("Step 4: Add sugar and milk.");
}

async function step5() {
  await waitAndLog("Step 5: Strain the tea into a cup.");
}

async function step6() {
  await waitAndLog("Step 6: Serve hot.");
}

async function enjoyTea() {
  await waitAndLog("Enjoy your tea!");
}

// Main async function to make tea
async function makeTea() {
  await step1();
  await step2();
  await step3();
  await step4();
  await step5();
  await step6();
  await enjoyTea();
}

// Run the async function
makeTea(); 