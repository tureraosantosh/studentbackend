function task1(callback) {
  setTimeout(() => {
    console.log("Step 1: Boil water.");
    callback();
  }, 500);
}

function task2(callback) {
  setTimeout(() => {
    console.log("Step 2: Add tea leaves to the boiling water.");
    callback();
  }, 500);
}

function task3(callback) {
  setTimeout(() => {
    console.log("Step 3: Let it brew for 2 minutes.");
    callback();
  }, 500);
}

function task4(callback) {
  setTimeout(() => {
    console.log("Step 4: Add sugar and milk.");
    callback();
  }, 500);
}

function task5(callback) {
  setTimeout(() => {
    console.log("Step 5: Strain the tea into a cup.");
    callback();
  }, 500);
}

function task6(callback) {
  setTimeout(() => {
    console.log("Step 6: Serve hot.");
    callback();
  }, 500);
}

task1(() => {
  task2(() => {
    task3(() => {
      task4(() => {
        task5(() => {
          task6(() => {
            // Done
          });
        });
      });
    });
  });
}); 