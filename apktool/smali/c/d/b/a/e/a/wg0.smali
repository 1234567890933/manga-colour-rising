.class public final Lc/d/b/a/e/a/wg0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/a52;


# static fields
.field public static final a:Lc/d/b/a/e/a/a52;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/wg0;

    invoke-direct {v0}, Lc/d/b/a/e/a/wg0;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/wg0;->a:Lc/d/b/a/e/a/a52;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(I)Z
    .locals 2

    const/4 v0, 0x1

    if-eqz p1, :cond_4

    if-eq p1, v0, :cond_3

    const/4 v1, 0x2

    if-eq p1, v1, :cond_2

    const/4 v1, 0x3

    if-eq p1, v1, :cond_1

    const/4 v1, 0x4

    if-eq p1, v1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    sget-object p1, Lc/d/b/a/e/a/xh0;->g:Lc/d/b/a/e/a/xh0;

    goto :goto_0

    :cond_1
    sget-object p1, Lc/d/b/a/e/a/xh0;->f:Lc/d/b/a/e/a/xh0;

    goto :goto_0

    :cond_2
    sget-object p1, Lc/d/b/a/e/a/xh0;->e:Lc/d/b/a/e/a/xh0;

    goto :goto_0

    :cond_3
    sget-object p1, Lc/d/b/a/e/a/xh0;->d:Lc/d/b/a/e/a/xh0;

    goto :goto_0

    :cond_4
    sget-object p1, Lc/d/b/a/e/a/xh0;->c:Lc/d/b/a/e/a/xh0;

    :goto_0
    if-eqz p1, :cond_5

    return v0

    :cond_5
    const/4 p1, 0x0

    return p1
.end method
