.class public final enum Lc/d/b/a/e/a/cr2;
.super Ljava/lang/Enum;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/z42;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/d/b/a/e/a/cr2;",
        ">;",
        "Lc/d/b/a/e/a/z42;"
    }
.end annotation


# static fields
.field public static final enum c:Lc/d/b/a/e/a/cr2;

.field public static final enum d:Lc/d/b/a/e/a/cr2;

.field public static final enum e:Lc/d/b/a/e/a/cr2;

.field public static final enum f:Lc/d/b/a/e/a/cr2;

.field public static final synthetic g:[Lc/d/b/a/e/a/cr2;


# instance fields
.field public final b:I


# direct methods
.method public static constructor <clinit>()V
    .locals 9

    new-instance v0, Lc/d/b/a/e/a/cr2;

    const-string v1, "VIDEO_ERROR_CODE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lc/d/b/a/e/a/cr2;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lc/d/b/a/e/a/cr2;->c:Lc/d/b/a/e/a/cr2;

    new-instance v1, Lc/d/b/a/e/a/cr2;

    const-string v3, "OPENGL_RENDERING_FAILED"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lc/d/b/a/e/a/cr2;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lc/d/b/a/e/a/cr2;->d:Lc/d/b/a/e/a/cr2;

    new-instance v3, Lc/d/b/a/e/a/cr2;

    const-string v5, "CACHE_LOAD_FAILED"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v6}, Lc/d/b/a/e/a/cr2;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lc/d/b/a/e/a/cr2;->e:Lc/d/b/a/e/a/cr2;

    new-instance v5, Lc/d/b/a/e/a/cr2;

    const-string v7, "ANDROID_TARGET_API_TOO_LOW"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v8}, Lc/d/b/a/e/a/cr2;-><init>(Ljava/lang/String;II)V

    sput-object v5, Lc/d/b/a/e/a/cr2;->f:Lc/d/b/a/e/a/cr2;

    const/4 v7, 0x4

    new-array v7, v7, [Lc/d/b/a/e/a/cr2;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    sput-object v7, Lc/d/b/a/e/a/cr2;->g:[Lc/d/b/a/e/a/cr2;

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

    iput p3, p0, Lc/d/b/a/e/a/cr2;->b:I

    return-void
.end method

.method public static values()[Lc/d/b/a/e/a/cr2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/cr2;->g:[Lc/d/b/a/e/a/cr2;

    invoke-virtual {v0}, [Lc/d/b/a/e/a/cr2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/d/b/a/e/a/cr2;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "<"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-class v1, Lc/d/b/a/e/a/cr2;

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

    iget v1, p0, Lc/d/b/a/e/a/cr2;->b:I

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
