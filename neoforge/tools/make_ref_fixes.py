#!/usr/bin/env python3
"""Find leftover Yarn/Fabric method references in the remapped game JAR and
produce a TSV for RefFixer.java: kind, owner, oldName, newName, descriptor."""
import struct
import zipfile
import sys
from pathlib import Path

GAME = Path(sys.argv[1])
MC = Path(sys.argv[2])
OUT = Path(sys.argv[3])


def parse_cp(data):
    p = 8
    n = struct.unpack_from('>H', data, p)[0]
    p += 2
    cp = [None] * n
    i = 1
    while i < n:
        tag = data[p]
        p += 1
        if tag == 1:
            l = struct.unpack_from('>H', data, p)[0]
            p += 2
            cp[i] = data[p:p + l].decode('utf-8', 'replace')
            p += l
        elif tag in (3, 4):
            cp[i] = struct.unpack_from('>I', data, p)[0]
            p += 4
        elif tag in (5, 6):
            cp[i] = struct.unpack_from('>Q', data, p)[0]
            p += 8
            i += 1
        elif tag == 7:
            cp[i] = ('class', struct.unpack_from('>H', data, p)[0])
            p += 2
        elif tag in (8, 16, 19, 20):
            cp[i] = struct.unpack_from('>H', data, p)[0]
            p += 2
        elif tag in (9, 10, 11):
            cp[i] = ('ref', tag) + struct.unpack_from('>HH', data, p)
            p += 4
        elif tag == 12:
            cp[i] = ('nt',) + struct.unpack_from('>HH', data, p)
            p += 4
        elif tag == 15:
            cp[i] = ('lm', data[p])
            p += 3
        elif tag in (17, 18):
            cp[i] = ('dyn',) + struct.unpack_from('>HH', data, p)
            p += 4
        else:
            raise ValueError(tag)
        i += 1
    return cp


def declared_members(data, cp, pairs):
    p = 8
    n = struct.unpack_from('>H', data, p)[0]
    p += 2
    i = 1
    while i < n:
        tag = data[p]
        p += 1
        if tag == 1:
            l = struct.unpack_from('>H', data, p)[0]
            p += 2 + l
        elif tag in (3, 4):
            p += 4
        elif tag in (5, 6):
            p += 8
            i += 1
        elif tag == 7:
            p += 2
        elif tag in (8, 16, 19, 20):
            p += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            p += 4
        elif tag == 15:
            p += 3
        i += 1
    p += 6  # access, this_class, super_class
    ic = struct.unpack_from('>H', data, p)[0]
    p += 2 + 2 * ic
    for _ in range(2):  # fields and methods
        count = struct.unpack_from('>H', data, p)[0]
        p += 2
        for _ in range(count):
            p += 2
            ni, di = struct.unpack_from('>HH', data, p)
            p += 4
            if isinstance(cp[ni], str) and isinstance(cp[di], str):
                pairs.add((cp[ni], cp[di]))
            ac = struct.unpack_from('>H', data, p)[0]
            p += 2
            for _ in range(ac):
                l = struct.unpack_from('>I', data, p + 2)[0]
                p += 6 + l


def members(path, pairs):
    with zipfile.ZipFile(path) as z:
        for name in z.namelist():
            if not name.endswith('.class'):
                continue
            try:
                data = z.read(name)
                cp = parse_cp(data)
                declared_members(data, cp, pairs)
            except Exception:
                continue
            for x in cp:
                if not (isinstance(x, tuple) and x[0] == 'nt'):
                    continue
                try:
                    a, b = cp[x[1]], cp[x[2]]
                    if isinstance(a, str) and isinstance(b, str):
                        pairs.add((a, b))
                except (IndexError, TypeError):
                    pass


def refs(path, kind):
    out = set()
    with zipfile.ZipFile(path) as z:
        for name in z.namelist():
            if not name.endswith('.class'):
                continue
            try:
                cp = parse_cp(z.read(name))
            except Exception:
                continue
            for x in cp:
                if not (isinstance(x, tuple) and x[0] == 'ref'):
                    continue
                try:
                    if x[1] != (9 if kind == 'f' else 10) and not (kind == 'm' and x[1] == 11):
                        continue
                    ce, nt = cp[x[2]], cp[x[3]]
                    if not (isinstance(ce, tuple) and ce[0] == 'class'):
                        continue
                    owner = cp[ce[1]]
                    if not (isinstance(nt, tuple) and nt[0] == 'nt'):
                        continue
                    mn, md = cp[nt[1]], cp[nt[2]]
                    if all(isinstance(v, str) for v in (owner, mn, md)) and owner.startswith('net/minecraft/'):
                        out.add((owner, mn, md))
                except (IndexError, TypeError):
                    pass
    return out


RENAMES = {
    "getWorld": "level", "isClient": "isClientSide", "world": "level",
    "getPos": "position", "getEyePos": "getEyePosition", "getUuid": "getUUID",
    "getStackInHand": "getItemInHand", "getStack": "getItem", "setStack": "setItem",
    "isValid": "canPlaceItem", "addStack": "addItem", "canInsert": "canPlaceItem",
    "getDefaultState": "defaultBlockState", "isOf": "is", "isIn": "is",
    "get": "getValue", "getHardness": "getDestroySpeed",
    "getMiningSpeedMultiplier": "getDestroySpeed", "decrement": "shrink",
    "areEqual": "isSameItem", "areItemsAndComponentsEqual": "isSameItemSameComponents",
    "isSuitableFor": "isCorrectToolForDrops", "isStill": "isSource",
    "getStill": "getFlowing", "matchesType": "isSame",
    "up": "above", "down": "below", "toImmutable": "immutable",
    "fromLong": "of", "getSquaredDistance": "distSqr", "add": "offset",
    "iterate": "betweenClosed", "ofFloored": "atLowerCornerOf",
    "getOffsetX": "stepX", "getOffsetY": "stepY", "getOffsetZ": "stepZ",
    "rotateYClockwise": "getClockWise", "matchesKey": "is",
    "getClosestPlayer": "findClosestPlayer", "getTopY": "getHeight",
    "getTimeOfDay": "getDayTime", "getLightLevel": "getMaxLocalRawBrightness",
    "getDimension": "dimensionType", "getDimensionEntry": "dimensionTypeRegistration",
    "getChunkManager": "getChunkSource", "getBottomY": "getMinY",
    "getEntityById": "getEntity", "getNonSpectatingEntities": "getEntities",
    "getOtherEntities": "getEntities", "raycast": "clip",
    "breakBlock": "destroyBlock", "setBlockBreakingInfo": "addDestroyEffect",
    "canSetBlock": "isLoadedAndInBounds", "hasRain": "isRainingAt",
    "spawnParticles": "sendParticles", "lookAt": "setLookAt",
    "moveTo": "moveTo", "isIdle": "isDone", "startMovingTo": "moveTo",
    "getMaxHeadRotation": "getMaxHeadXRot", "isClimbing": "onClimbable",
    "isTouchingWater": "isInWater", "getHeadYaw": "getYHeadRot",
    "headYaw": "yHeadRot", "prevHeadYaw": "yHeadRotO", "bodyYaw": "yBodyRot",
    "getVelocity": "getFlow", "lengthSquared": "lengthSqr",
    "horizontalLengthSquared": "horizontalLengthSqr", "squaredDistanceTo": "distanceToSqr",
    "multiply": "scale", "dotProduct": "dot", "ofCenter": "atCenterOf",
    "ofBottomCenter": "atBottomCenterOf", "fromPolar": "fromPolarCoordinates",
    "expand": "inflate", "contract": "deflate", "getBoundingBoxes": "toAabbs",
    "getMax": "max", "getMin": "min", "absent": "of",
    "GENERIC_MOVEMENT_SPEED": "MOVEMENT_SPEED", "ORIGIN": "ZERO",
    "hasLabel": "shouldShowName", "getLightmapCoordinates": "getLightmapCoords",
    "getEntityCutoutNoCull": "entityCutoutNoCull", "textRenderer": "font",
    "wrapLines": "splitLines", "getWidth": "width", "getPart": "getModelPart",
    "dataType": "serializer", "getData": "value", "handler": "serializer",
}

existing = set()
members(MC, existing)
lines = []
for kind, refs_set in (('m', refs(GAME, 'm')), ('f', refs(GAME, 'f'))):
    for owner, name, desc in sorted(refs_set):
        if (name, desc) in existing:
            continue
        target = RENAMES.get(name)
        if owner == 'net/minecraft/resources/ResourceLocation' and name == 'of':
            target = 'fromNamespaceAndPath' if desc == '(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/resources/ResourceLocation;' else 'parse'
        if owner == 'net/minecraft/world/phys/Vec3' and name == 'of':
            target = 'at'
        if owner == 'net/minecraft/world/entity/EntityType$Builder':
            target = {'create': 'of', 'dimensions': 'sized',
                      'maxTrackingRange': 'setTrackingRange'}.get(name, target)
        if owner == 'net/minecraft/core/registries/BuiltInRegistries' and name == 'SCREEN_HANDLER':
            target = 'MENU'
        if kind == 'f' and name.startswith('GENERIC_') and 'Attributes' in owner:
            target = name[len('GENERIC_'):]
        if owner == 'net/minecraft/world/flag/FeatureFlags' and name == 'VANILLA_FEATURES':
            target = 'VANILLA_SET'
        if kind == 'f' and owner == 'net/minecraft/world/entity/ai/attributes/Attributes' and name.startswith('PLAYER_'):
            target = name[len('PLAYER_'):]
        if kind == 'f' and owner == 'net/minecraft/world/inventory/InventoryMenu' and name.startswith('EMPTY_') and name.endswith('_SLOT_TEXTURE'):
            target = 'EMPTY_ARMOR_SLOT_' + name[len('EMPTY_'):-len('_SLOT_TEXTURE')]
        if target and (target, desc) in existing:
            lines.append(f"{kind}\t{owner}\t{name}\t{target}\t{desc}")
OUT.write_text("\n".join(lines) + "\n")
print(f"wrote {OUT}: {len(lines)} fixes")
