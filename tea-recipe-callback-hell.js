console.log("Step 1: Boil water.");
setTimeout(() => {
  console.log("Step 2: Add tea leaves to the boiling water.");
  setTimeout(() => {
    console.log("Step 3: Let it brew for 2 minutes.");
    setTimeout(() => {
      console.log("Step 4: Add sugar and milk.");
      setTimeout(() => {
        console.log("Step 5: Strain the tea into a cup.");
        setTimeout(() => {
          console.log("Step 6: Serve hot.");
        }, 500);
      }, 500);
    }, 500);
  }, 500);
}, 500); 