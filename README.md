## Digit Predictor
- A KNN model that predicts handdrawn digits (0-9) 

## The Problem
- Handwritten digits can be difficult for software to recognize. 
- I want to build a simple ML tool that can predict handwritten digits into typed numbers. 
- This is especially meaningful because I see the potential of turning handwritten notes into computer font that is easily readable.

## How It Works
### Part 1: 
- After Git Clone, open the folder "Number Recognition"
- cd the folder "Java"
- Run Background.java with `java Background.java`
- When it runs, there will be a window display that allows you to draw in a canvas (gray background). 
- You can press clear if you want to clear the canvas.
- Once completed, you can press the Predict Button

### Part 2:
- Head over to `model.ipynb` 
- Make sure to download Jupyter extension and use a virtual Environment
- Run every block of program.
- There should be a prediction digit at the terminal. 

### Very Important Note:
- During Export/Import of CSV, you can change the directory of export.
- Change the export directory at `UI.java`, under `class Buttons`, at `try PrintWriter` line
- Change the import directory at `model.ipynb`, under block, first line that shows:
`df = pd.read_csv("D:/Data Science Project/numbers.csv")`

## Roadmap 
- [x] Model Preparation
    * [x] Loaded UCI Dataset
    * [x] Built a KNN Model
    * [x] Low Error in KNN Model Prediction
- [x] User Input
    * [x] Allows user to hand draw freely in gray canvas
    * [x] Functionality of Button Works
    * [x] Collected coordinates of hand drawn inputs in a CSV
    * [x] Export CSV into a designated directory
- [x] Prediction Results
    * [x] Undergo Normalisation and Spatial Resampling
    * [x] Ability to predict and present the result.

## Tech stack: 
* Language: Python, Java
* Libraries: Swing, Awt, Pandas, IO, Util, Numpy
* External tools: (Bash for prediction output)
* Data storage: CSV File.

## Installation Setup Instructions:
- Install Jupyter Notebook
- Install Python library
- Install JDK 
- Install Python for Virtual Environment for Juypter Kernel
- Install Bash (optional)
- Recommended IDE: Vs Code

## Video Walkthrough link:
- <Link>