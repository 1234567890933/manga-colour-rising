.class public final enum Lc/d/b/a/e/a/h02;
.super Ljava/lang/Enum;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/z42;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/d/b/a/e/a/h02;",
        ">;",
        "Lc/d/b/a/e/a/z42;"
    }
.end annotation


# static fields
.field public static final enum c:Lc/d/b/a/e/a/h02;

.field public static final enum d:Lc/d/b/a/e/a/h02;

.field public static final enum e:Lc/d/b/a/e/a/h02;

.field public static final enum f:Lc/d/b/a/e/a/h02;

.field public static final enum g:Lc/d/b/a/e/a/h02;

.field public static final synthetic h:[Lc/d/b/a/e/a/h02;


# instance fields
.field public final b:I


# direct methods
.method public static constructor <clinit>()V
    .locals 12

    new-instance v0, Lc/d/b/a/e/a/h02;

    const-string v1, "UNKNOWN_STATUS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lc/d/b/a/e/a/h02;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lc/d/b/a/e/a/h02;->c:Lc/d/b/a/e/a/h02;

    new-instance v1, Lc/d/b/a/e/a/h02;

    const-string v3, "ENABLED"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lc/d/b/a/e/a/h02;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lc/d/b/a/e/a/h02;->d:Lc/d/b/a/e/a/h02;

    new-instance v3, Lc/d/b/a/e/a/h02;

    const-string v5, "DISABLED"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v6}, Lc/d/b/a/e/a/h02;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lc/d/b/a/e/a/h02;->e:Lc/d/b/a/e/a/h02;

    new-instance v5, Lc/d/b/a/e/a/h02;

    const-string v7, "DESTROYED"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v8}, Lc/d/b/a/e/a/h02;-><init>(Ljava/lang/String;II)V

    sput-object v5, Lc/d/b/a/e/a/h02;->f:Lc/d/b/a/e/a/h02;

    new-instance v7, Lc/d/b/a/e/a/h02;

    const-string v9, "UNRECOGNIZED"

    const/4 v10, 0x4

    const/4 v11, -0x1

    invoke-direct {v7, v9, v10, v11}, Lc/d/b/a/e/a/h02;-><init>(Ljava/lang/String;II)V

    sput-object v7, Lc/d/b/a/e/a/h02;->g:Lc/d/b/a/e/a/h02;

    const/4 v9, 0x5

    new-array v9, v9, [Lc/d/b/a/e/a/h02;

    aput-object v0, v9, v2

    aput-object v1, v9, v4

    aput-object v3, v9, v6

    aput-object v5, v9, v8

    aput-object v7, v9, v10

    sput-object v9, Lc/d/b/a/e/a/h02;->h:[Lc/d/b/a/e/a/h02;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lc/d/b/a/e/a/h02;->b:I

    return-void
.end method

.method public static values()[Lc/d/b/a/e/a/h02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/h02;->h:[Lc/d/b/a/e/a/h02;

    invoke-virtual {v0}, [Lc/d/b/a/e/a/h02;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/d/b/a/e/a/h02;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "<"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-class v1, Lc/d/b/a/e/a/h02;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Lc/d/b/a/e/a/h02;->g:Lc/d/b/a/e/a/h02;

    if-eq p0, v1, :cond_1

    const-string v2, " number="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eq p0, v1, :cond_0

    .line 1
    iget v1, p0, Lc/d/b/a/e/a/h02;->b:I

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    const-string v1, " name="

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x3e

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
