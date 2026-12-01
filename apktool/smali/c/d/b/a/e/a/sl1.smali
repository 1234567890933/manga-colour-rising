.class public final enum Lc/d/b/a/e/a/sl1;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/d/b/a/e/a/sl1;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lc/d/b/a/e/a/sl1;

.field public static final enum c:Lc/d/b/a/e/a/sl1;

.field public static final enum d:Lc/d/b/a/e/a/sl1;

.field public static final enum e:Lc/d/b/a/e/a/sl1;

.field public static final synthetic f:[Lc/d/b/a/e/a/sl1;


# direct methods
.method public static constructor <clinit>()V
    .locals 9

    new-instance v0, Lc/d/b/a/e/a/sl1;

    const-string v1, "VIDEO_CONTROLS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/sl1;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lc/d/b/a/e/a/sl1;->b:Lc/d/b/a/e/a/sl1;

    new-instance v1, Lc/d/b/a/e/a/sl1;

    const-string v3, "CLOSE_AD"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lc/d/b/a/e/a/sl1;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lc/d/b/a/e/a/sl1;->c:Lc/d/b/a/e/a/sl1;

    new-instance v3, Lc/d/b/a/e/a/sl1;

    const-string v5, "NOT_VISIBLE"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lc/d/b/a/e/a/sl1;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lc/d/b/a/e/a/sl1;->d:Lc/d/b/a/e/a/sl1;

    new-instance v5, Lc/d/b/a/e/a/sl1;

    const-string v7, "OTHER"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lc/d/b/a/e/a/sl1;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lc/d/b/a/e/a/sl1;->e:Lc/d/b/a/e/a/sl1;

    const/4 v7, 0x4

    new-array v7, v7, [Lc/d/b/a/e/a/sl1;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    sput-object v7, Lc/d/b/a/e/a/sl1;->f:[Lc/d/b/a/e/a/sl1;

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

.method public static values()[Lc/d/b/a/e/a/sl1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/sl1;->f:[Lc/d/b/a/e/a/sl1;

    invoke-virtual {v0}, [Lc/d/b/a/e/a/sl1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/d/b/a/e/a/sl1;

    return-object v0
.end method
