.class public final enum Lc/d/b/a/e/a/go1;
.super Ljava/lang/Enum;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/z42;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/d/b/a/e/a/go1;",
        ">;",
        "Lc/d/b/a/e/a/z42;"
    }
.end annotation


# static fields
.field public static final enum c:Lc/d/b/a/e/a/go1;

.field public static final enum d:Lc/d/b/a/e/a/go1;

.field public static final synthetic e:[Lc/d/b/a/e/a/go1;


# instance fields
.field public final b:I


# direct methods
.method public static constructor <clinit>()V
    .locals 6

    new-instance v0, Lc/d/b/a/e/a/go1;

    const-string v1, "BLOCKED_REASON_UNKNOWN"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, Lc/d/b/a/e/a/go1;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lc/d/b/a/e/a/go1;->c:Lc/d/b/a/e/a/go1;

    new-instance v1, Lc/d/b/a/e/a/go1;

    const-string v4, "BLOCKED_REASON_BACKGROUND"

    const/4 v5, 0x2

    invoke-direct {v1, v4, v3, v5}, Lc/d/b/a/e/a/go1;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lc/d/b/a/e/a/go1;->d:Lc/d/b/a/e/a/go1;

    new-array v4, v5, [Lc/d/b/a/e/a/go1;

    aput-object v0, v4, v2

    aput-object v1, v4, v3

    sput-object v4, Lc/d/b/a/e/a/go1;->e:[Lc/d/b/a/e/a/go1;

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

    iput p3, p0, Lc/d/b/a/e/a/go1;->b:I

    return-void
.end method

.method public static values()[Lc/d/b/a/e/a/go1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/go1;->e:[Lc/d/b/a/e/a/go1;

    invoke-virtual {v0}, [Lc/d/b/a/e/a/go1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/d/b/a/e/a/go1;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "<"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-class v1, Lc/d/b/a/e/a/go1;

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

    const-string v1, " number="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lc/d/b/a/e/a/go1;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " name="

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
