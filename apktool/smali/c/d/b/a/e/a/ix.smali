.class public final synthetic Lc/d/b/a/e/a/ix;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;

.field public final c:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;Lorg/json/JSONObject;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ix;->b:Lc/d/b/a/e/a/ir;

    iput-object p2, p0, Lc/d/b/a/e/a/ix;->c:Lorg/json/JSONObject;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ix;->b:Lc/d/b/a/e/a/ir;

    iget-object v1, p0, Lc/d/b/a/e/a/ix;->c:Lorg/json/JSONObject;

    const-string v2, "AFMA_updateActiveView"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/qa;->t(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method
