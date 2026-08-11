Please work out as many things from the list below, in order.

I will follow up later with the location and starting hour (expect around 9:00 start, but still TBD).

# Prep-Work for Agentic Engineering Training

Prompts to paste to the agent are *in italic.*

## ⭐ Setup (mandatory)

### 1) Install an agent harness (best, preferred first):

- c1) Copilot **CLI** (best)
- c2) **Agents View** in Visual Studio Code
- c3) **Copilot Chat** in Visual Studio Code
- c4) **Copilot Chat** in **IntelliJ** or other JetBrains IDE (worst)

> If your employer does not offer you a CLI tool, get yourself a https://claude.com/pricing (≈20 EUR).
>
> Also, mind that the workshop can burn 1-3K AIC/day ⚠️

### 2) Clone the repository

- [https://github.com/victorrentea/petclinic](https://github.com/victorrentea/petclinic)

### 3) Start the agent in the project's folder and prompt it:

*start db, be, fe, grafana*

- Skip `grafana` if your machine cannot run Docker images.
- When done, at [http://localhost:4200](http://localhost:4200), you should see a dog,et owners"**.

## ⭐ Some Simple Tasks (recommended)

- Install Obra's **Superpowers**:
  - [Superpowers](httpsobra/superpowers
  - You should see a suggestion when you type: *`/brainstorm`*

- Solve ≥ 3 items in `README.md` → **Tasks** section:
  - #1
  - Any two others you like most

- Solve ≥ 1 item in `README.md` → **Tools** section in your work project.
  - Don't use your personal subscription ⚠️

## ⭐ Solve a Complex Task with Increasing Precision (recommended)

*(for 1-day workshop)*

### 0) Prepare / Warm-up

- Read:
  - [Issue #25 - Add pagination to owners grid](https://github.com/victorrentea/petclinic)

- Write down **5+ questions** and assumptions you'd address with the business (without AI help).
- Uninstall/disable Superpowers (if previously installed) to use the raw agent.

### #1) Direct Prompt

Tell your agent:

*implement the issue #25*

- Let the agent implement the feature.
- When done, play with the feature in your browser.
- Optional: Review the generated code if skilled in Angular and/or Spring.

### #2) Plan Mode

- In a new conversation, enter Plan Mode.
  - In a CLI, press `Shift+Tab` a few times.
- Send the same prompt as before.
- Answer the agent's questions.
- ⚠️ Stop before implementation to save tokens.

### #3) Prior Grilling ≈ Plan Mode++

- Open:
  - [Grilling Prompt](https://github.com/mattpocock/skills/blob/main/y/grilling/SKILL.md

- Paste the prompt into a new conversation, followed by:

  *... on issue #25*

- When tired, tell the agent:

  *fast forward with your suggestions over the remaining questions*

Questions to consider:

- How many **important** questions did you miss?
- How frequently did the questions **exceed your technical expertise**?

When done:

- Tell the agent to summarize questions and answers in a file called:

  *qa.md*

- ⚠️ Stop before implementation to save tokens.

### #4) Spec-Driven Development

Create a new branch.

#### Install OpenSpec

- [OpenSpec]enspec.dev/

#### Generate Specification

In a new conversation, use the file produced in step #3:

*`/openspec-propose @qa.md`*

- Review the four generated Markdown files.
- Prompt any corrections needed.

When satisfied, start implementation:

*`/openspec-apply`*

Expected implementation time: 20-60 minutes.

- Play with the feature in the browser.
- Review the generated code (optional).
- Compare implementation #4 against implementation #1.

## ⭐ Self-Study (optional, for enthusiasts)

### Videos

- **How AI Works** (OpenAI)
  - https://youtu.be/X-AWdfSFCHQ

- **Agentic Workshop** (Matt Pocock)
  - https://youtu.be/-QFHIoCo-Ko

- **AI State of the Union** (Simon Willison)
  - https://youtu.be/wc8FBhQtdsA

- **Beyond the Basics with Claude Code** (Daisy Hollman)
  - https://youtu.be/tuY2ChJIx48

### Reading

- **Claude Code Agent Hooks**
  - https://code.claude.com/docs/en/hooks#hook-lifecycle

- **Harness Engineering** by Kyle Mistele
  - https://www.humanlayer.dev/blog/skill-issue-harness-engineering-for-coding-agents

- **Flat Curve Society** by Steve Yegge
  - https://steve-yegge.medium.com/the-flat-curve-society-36c8b01eb33b
