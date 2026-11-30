## Digit Predictor
- A KNN model that predicts handdrawn digits (0-9) 

## The Problem
- Handwritten digits can be difficult for software to recognize. 
- I want to build a simple ML tool that can predict handwritten digits into typed numbers. 
- This is especially meaningful because I see the potential of turning handwritten notes into computer font that is easily readable.

## How It Works
Model:
1. Uses KNN model
2. Undergo KFold to reduce bias.

Part 1:
- User Draws something
- Each coordinate of the drawing is recorded
- Exported to CSV File

Part 2:
- Read by model.ipynb
- Coordinates are modified into DataFrame structure.
- Coordinates are normalised, and went spatial resampling to collect 8 points
- These 8 points are being predicted by the model to determine digit output. 

### Diagram:
![alt text](image-1.png)

### Very Important Note:
- During Export/Import of CSV, you can change the directory of export.
- Change the export directory at `UI.java`, under `class Buttons`, at `try PrintWriter` line
- Change the import directory at `model.ipynb`, under block, first line that shows:
`df = pd.read_csv("Java/numbers.csv")`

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
* Libraries: Swing, Awt, Pandas, IO, Util, Numpy, Scikit Learn
* External tools: Jupyter Notebook
* Data storage: CSV File.

## Installation Setup Instructions:
### Supported Setup:
- Linux
- JDK 25 
- Python 3.12.10
- Internet **must** be present to download dataset.

### Install Git
* `sudo apt install git`
> dnf is used if it's Fedora family distruibution.

### Cloning and enter repository
* `git clone https://github.com/Basil1361/Number-Recognition`

### Install Python Library:
Option 1: 
Go to `https://www.python.org/downloads/` to download python. 

Option 2: 
`sudo apt install python3`

Download
`sudo apt install pip`

### Setup Virtual Environment:
> Create this from the project root 
`python3 -m venv .venv`
> Activation command for the chosen shell.
 `source .venv/Scripts/activate`
or `source .venv/bin/activate`

After that: you should download these dependencies:
- `pip install ipykernel`
- `pip install pandas`
- `pip install numpy`
- `pip install scikit-learn`

### Install Jupyter Notebook
- `pip install jupyterlab`

### Specify the browser kernel.
- `python -m ipykernel install --user --name=number-recognition --display-name="Number Recognition (.venv)"`

### Install JDK 25
Option 1: 
- Go to `https://www.oracle.com/java/technologies/downloads/` and download JDK 25.

Option 2:
`sudo dnf install -y java-25-openjdk-devel`

## After that, Follow this sequence.
> After Navigating to project root
1. `cd` "Number-Recognition", then `cd` "Java"
2. Run Background.java with `java Background.java`
3. When it runs, there will be a window display that allows you to draw in a canvas (gray background). 
4. You can press clear if you want to clear the canvas.
5. Once completed, press the Predict Button

### Part 2:
Option 1: 
- Use `cd ..`, head to project root.
- Make sure the .venv is activated
- Run:
`jupyter nbconvert --to notebook --execute model.ipynb --output model-executed.ipynb --ExecutePreprocessor.timeout=600`
- Results are in:
`grep -o 'Predicted digit: [0-9]*' model-executed.ipynb | grep -o '[0-9]*'`

Option 2:
- go to project root where you install jupyter, ensure .venv is activated.
- Run `jupyter lab` 
- Browser needed! 
- Can change directory of export/import of csv file, and can run the entire cell to show output.
## Example Output:
Option 1: 
![alt text](image-2.png)

Option 2:
![alt text](image-3.png)

## Video Walkthrough link:
- https://canva.link/artv8hhnls7dpyp

## Additional Reference Used:
### UI
#### Layout Box:
https://docs.oracle.com/javase/tutorial/uiswing/layout/box.html

#### Drawing: 
https://docs.oracle.com/javase/tutorial/uiswing/painting/step2.html

#### Coordinate:
https://docs.oracle.com/javase/tutorial/2d/overview/coordinate.html

---
### Model: 
#### Spatial Resampling
https://www.redblobgames.com/grids/line-drawing/#interpolation
https://numpy.org/doc/stable/reference/generated/numpy.interp.html

#### Syntax Documentation
https://www.w3schools.com/c/ref_math_hypot.php

#### Dataset:
https://archive.ics.uci.edu/dataset/81/pen+based+recognition+of+handwritten+digits
