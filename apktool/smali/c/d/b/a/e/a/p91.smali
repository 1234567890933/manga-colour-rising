.class public final synthetic Lc/d/b/a/e/a/p91;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# static fields
.field public static final a:Lc/d/b/a/e/a/tp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/p91;

    invoke-direct {v0}, Lc/d/b/a/e/a/p91;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/p91;->a:Lc/d/b/a/e/a/tp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v0, Lc/d/b/a/e/a/s91;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/s91;-><init>(Ljava/lang/String;)V

    return-object v0
.end method
