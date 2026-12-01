.class public final enum Lc/d/b/a/e/d/q4;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/d/b/a/e/d/q4;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lc/d/b/a/e/d/q4;

.field public static final enum c:Lc/d/b/a/e/d/q4;

.field public static final enum d:Lc/d/b/a/e/d/q4;

.field public static final enum e:Lc/d/b/a/e/d/q4;

.field public static final synthetic f:[Lc/d/b/a/e/d/q4;


# direct methods
.method public static constructor <clinit>()V
    .locals 9

    new-instance v0, Lc/d/b/a/e/d/q4;

    const-string v1, "SCALAR"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lc/d/b/a/e/d/q4;-><init>(Ljava/lang/String;IZ)V

    sput-object v0, Lc/d/b/a/e/d/q4;->b:Lc/d/b/a/e/d/q4;

    new-instance v1, Lc/d/b/a/e/d/q4;

    const-string v3, "VECTOR"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lc/d/b/a/e/d/q4;-><init>(Ljava/lang/String;IZ)V

    sput-object v1, Lc/d/b/a/e/d/q4;->c:Lc/d/b/a/e/d/q4;

    new-instance v3, Lc/d/b/a/e/d/q4;

    const-string v5, "PACKED_VECTOR"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v4}, Lc/d/b/a/e/d/q4;-><init>(Ljava/lang/String;IZ)V

    sput-object v3, Lc/d/b/a/e/d/q4;->d:Lc/d/b/a/e/d/q4;

    new-instance v5, Lc/d/b/a/e/d/q4;

    const-string v7, "MAP"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v2}, Lc/d/b/a/e/d/q4;-><init>(Ljava/lang/String;IZ)V

    sput-object v5, Lc/d/b/a/e/d/q4;->e:Lc/d/b/a/e/d/q4;

    const/4 v7, 0x4

    new-array v7, v7, [Lc/d/b/a/e/d/q4;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    sput-object v7, Lc/d/b/a/e/d/q4;->f:[Lc/d/b/a/e/d/q4;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static values()[Lc/d/b/a/e/d/q4;
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/q4;->f:[Lc/d/b/a/e/d/q4;

    invoke-virtual {v0}, [Lc/d/b/a/e/d/q4;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/d/b/a/e/d/q4;

    return-object v0
.end method
