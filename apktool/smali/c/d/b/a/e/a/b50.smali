.class public final synthetic Lc/d/b/a/e/a/b50;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/p80;


# static fields
.field public static final a:Lc/d/b/a/e/a/p80;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/b50;

    invoke-direct {v0}, Lc/d/b/a/e/a/b50;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/b50;->a:Lc/d/b/a/e/a/p80;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/g50;

    const/16 v0, 0xb

    const/4 v1, 0x0

    invoke-static {v0, v1, v1}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/g50;->b0(Lc/d/b/a/e/a/xr2;)V

    return-void
.end method
