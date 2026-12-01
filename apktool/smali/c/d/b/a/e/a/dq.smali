.class public final Lc/d/b/a/e/a/dq;
.super Lc/d/b/a/e/a/av;
.source ""


# static fields
.field public static final c:Lc/d/b/a/e/a/dq;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/dq;

    invoke-direct {v0}, Lc/d/b/a/e/a/dq;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/dq;->c:Lc/d/b/a/e/a/dq;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/av;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;[BLjava/lang/String;)Lc/d/b/a/e/a/ty;
    .locals 0

    const-string p2, "moov"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    new-instance p1, Lc/d/b/a/e/a/t00;

    invoke-direct {p1}, Lc/d/b/a/e/a/t00;-><init>()V

    return-object p1

    :cond_0
    const-string p2, "mvhd"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance p1, Lc/d/b/a/e/a/u10;

    invoke-direct {p1}, Lc/d/b/a/e/a/u10;-><init>()V

    return-object p1

    :cond_1
    new-instance p2, Lc/d/b/a/e/a/u20;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/u20;-><init>(Ljava/lang/String;)V

    return-object p2
.end method
