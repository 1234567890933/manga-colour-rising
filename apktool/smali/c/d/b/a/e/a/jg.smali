.class public final enum Lc/d/b/a/e/a/jg;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/d/b/a/e/a/jg;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum c:Lc/d/b/a/e/a/jg;

.field public static final enum d:Lc/d/b/a/e/a/jg;

.field public static final enum e:Lc/d/b/a/e/a/jg;

.field public static final synthetic f:[Lc/d/b/a/e/a/jg;


# instance fields
.field public final b:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 8

    new-instance v0, Lc/d/b/a/e/a/jg;

    const-string v1, "HTML_DISPLAY"

    const/4 v2, 0x0

    const-string v3, "htmlDisplay"

    invoke-direct {v0, v1, v2, v3}, Lc/d/b/a/e/a/jg;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lc/d/b/a/e/a/jg;->c:Lc/d/b/a/e/a/jg;

    new-instance v1, Lc/d/b/a/e/a/jg;

    const-string v3, "NATIVE_DISPLAY"

    const/4 v4, 0x1

    const-string v5, "nativeDisplay"

    invoke-direct {v1, v3, v4, v5}, Lc/d/b/a/e/a/jg;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lc/d/b/a/e/a/jg;->d:Lc/d/b/a/e/a/jg;

    new-instance v3, Lc/d/b/a/e/a/jg;

    const-string v5, "VIDEO"

    const/4 v6, 0x2

    const-string v7, "video"

    invoke-direct {v3, v5, v6, v7}, Lc/d/b/a/e/a/jg;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, Lc/d/b/a/e/a/jg;->e:Lc/d/b/a/e/a/jg;

    const/4 v5, 0x3

    new-array v5, v5, [Lc/d/b/a/e/a/jg;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lc/d/b/a/e/a/jg;->f:[Lc/d/b/a/e/a/jg;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lc/d/b/a/e/a/jg;->b:Ljava/lang/String;

    return-void
.end method

.method public static values()[Lc/d/b/a/e/a/jg;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/jg;->f:[Lc/d/b/a/e/a/jg;

    invoke-virtual {v0}, [Lc/d/b/a/e/a/jg;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/d/b/a/e/a/jg;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/jg;->b:Ljava/lang/String;

    return-object v0
.end method
