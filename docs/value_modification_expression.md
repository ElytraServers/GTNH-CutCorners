# Value Modification Expression

## Basic Expression

Basic expressions can be 4 patterns:

1. `~`: do nothing, the original value is kept as-is. (not support attributes!)
2. `=100`: replace the original value to a fixed value.
3. `+50` or `-20`: add or subtract.
4. `*1.5`: multiply

### Examples

#### 1 tick recipes

`S:generalModification==1{min=1}`

The expression is `=1{min=1}`; attribute `{min=1}` is used to ensure that the duration won't be less than 1 tick, or
it's likely causing error.

#### Ender IO item conduit extraction interval

To set a fixed cooldown of 10 ticks (0.5 seconds at 20 TPS) after each successful transfer,
change only this line in `config/CutCorners-1.cfg`.

```properties
I:enderIoItemConduitExtractInterval=10
```

The interval applies to all item conduits. The default (`-1`) keeps Ender IO's batch-dependent timing.
The existing `enderIoItemConduitMaxExtractAmountModification` expression still controls the extraction limit.

For multiple destinations, enable **Round Robin** on the extracting connection to rotate between targets.
For optional single-item distribution, use `=1` as the extraction limit expression. With larger batches,
the number of items received by each destination can vary.

#### 100 percent water purification

`S:waterPurificationPlantSuccessChance==100`

## Attributes

Attributes are used to correct the modified value, to ensure that the value is valid.

`~` doesn't support attributes, so use something like `+0{max=100}` or `*1{min=1}`.

### Min and Max

`{min=1}` means the value won't be less than 1.
`{max=100}` means the value won't be greater than 100.
