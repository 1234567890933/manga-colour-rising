.class public Lc/b/a/h$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final a:Lc/b/a/m/n;

.field public final synthetic b:Lc/b/a/h;


# direct methods
.method public constructor <init>(Lc/b/a/h;Lc/b/a/m/n;)V
    .locals 0

    iput-object p1, p0, Lc/b/a/h$b;->b:Lc/b/a/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/b/a/h$b;->a:Lc/b/a/m/n;

    return-void
.end method
