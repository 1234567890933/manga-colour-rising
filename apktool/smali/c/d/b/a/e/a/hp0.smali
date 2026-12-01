.class public final enum Lc/d/b/a/e/a/hp0;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/d/b/a/e/a/hp0;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lc/d/b/a/e/a/hp0;

.field public static final enum c:Lc/d/b/a/e/a/hp0;

.field public static final enum d:Lc/d/b/a/e/a/hp0;

.field public static final synthetic e:[Lc/d/b/a/e/a/hp0;


# direct methods
.method public static constructor <clinit>()V
    .locals 7

    new-instance v0, Lc/d/b/a/e/a/hp0;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/hp0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lc/d/b/a/e/a/hp0;->b:Lc/d/b/a/e/a/hp0;

    new-instance v1, Lc/d/b/a/e/a/hp0;

    const-string v3, "SHAKE"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lc/d/b/a/e/a/hp0;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lc/d/b/a/e/a/hp0;->c:Lc/d/b/a/e/a/hp0;

    new-instance v3, Lc/d/b/a/e/a/hp0;

    const-string v5, "FLICK"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lc/d/b/a/e/a/hp0;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lc/d/b/a/e/a/hp0;->d:Lc/d/b/a/e/a/hp0;

    const/4 v5, 0x3

    new-array v5, v5, [Lc/d/b/a/e/a/hp0;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lc/d/b/a/e/a/hp0;->e:[Lc/d/b/a/e/a/hp0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static values()[Lc/d/b/a/e/a/hp0;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/hp0;->e:[Lc/d/b/a/e/a/hp0;

    invoke-virtual {v0}, [Lc/d/b/a/e/a/hp0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/d/b/a/e/a/hp0;

    return-object v0
.end method
