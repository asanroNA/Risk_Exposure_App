## Business Units
* Key Features
    -<COMPLETE> POST (name, division, region, op_status) 
    - *NOT_COMPLETE* Dashboard - View all units, their active exposure count, key profile metrics.
        - GET 
    -  <COMPLETE> PUT (Business_Units) /* which details? */
    - <COMPLETE><DELETE(Business_Unit)>
        -<FRONTEND> Confirmation Dialogs

    *DEACTIVATE/ACTIVATE* feature
## Risk Factor
* Key Features
    - <COMPLETE> POST (name, rsik_category, severity_level, description)
    - <COMPLETE> PUT - update existing records
    - <COMPLETE> DELETE - remove risk factors, inlcude confirmation step
    - GET - view all risk factors
        - *NOT_COMPLETE* search & filter 
            - based on risk factor name, category, severity level
                - *combined filters?* 
## Exposure
* Key Features
    - POST - create exposure object by linking BusinessUnit and risk factor
        ((Business_unit, risk_factor), exposure_level, assessment_date, mitigation_notes)
    - PUT - edit a record
        - only edit exposure_level, assessment_date, mitigation_notes
    - DELETE - when unlinking risk from unit, delete exposure record
        - include confirmation step
    - GET - From business unit - view all risk factors assigned to unit
    - GET - From risk factor - view all business units exposed to given risk factor

## EDGE CASES
- CASE - attempt to assign risk factor of same type to a Unit.
        Risk factor for that link will prompted, then updated if confirmed.

- CASE - updating an INACTIVE unit.
        Prompted that unit is INACTIVE, and prompt if user wants to activate and update UNIT.

## STRETCH GOALS
- SEARCH AND FILTER -
    - search and filter options across business unit list and risk catalog to help users quickly find what they need

- Mitigation Status Tracking -
    - Add a mitigation status field (Not Started, In Progress, 
    Resolved) to each exposure record and display progress indicators on the Business Unit detail page



