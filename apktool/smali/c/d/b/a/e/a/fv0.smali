.class public final Lc/d/b/a/e/a/fv0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ig;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/lang/String;)Lc/d/b/a/e/a/ul1;
    .locals 1

    const-string v0, "native"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Lc/d/b/a/e/a/ul1;->c:Lc/d/b/a/e/a/ul1;

    return-object p0

    :cond_0
    const-string v0, "javascript"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    sget-object p0, Lc/d/b/a/e/a/ul1;->d:Lc/d/b/a/e/a/ul1;

    return-object p0

    :cond_1
    sget-object p0, Lc/d/b/a/e/a/ul1;->e:Lc/d/b/a/e/a/ul1;

    return-object p0
.end method

.method public static b(Ljava/lang/String;)Lc/d/b/a/e/a/tl1;
    .locals 4

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, -0x41cfa846

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eq v0, v1, :cond_2

    const v1, 0x4e906dcd

    if-eq v0, v1, :cond_1

    const v1, 0x768243c0

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "onePixel"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    move p0, v2

    goto :goto_1

    :cond_1
    const-string v0, "definedByJavascript"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    move p0, v3

    goto :goto_1

    :cond_2
    const-string v0, "beginToRender"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    const/4 p0, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 p0, -0x1

    :goto_1
    if-eqz p0, :cond_6

    if-eq p0, v3, :cond_5

    if-eq p0, v2, :cond_4

    sget-object p0, Lc/d/b/a/e/a/tl1;->d:Lc/d/b/a/e/a/tl1;

    return-object p0

    :cond_4
    sget-object p0, Lc/d/b/a/e/a/tl1;->g:Lc/d/b/a/e/a/tl1;

    return-object p0

    :cond_5
    sget-object p0, Lc/d/b/a/e/a/tl1;->c:Lc/d/b/a/e/a/tl1;

    return-object p0

    :cond_6
    sget-object p0, Lc/d/b/a/e/a/tl1;->f:Lc/d/b/a/e/a/tl1;

    return-object p0
.end method

.method public static c(Ljava/lang/String;)Lc/d/b/a/e/a/rl1;
    .locals 4

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, -0x16d03d69

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eq v0, v1, :cond_2

    const v1, 0x6b0147b

    if-eq v0, v1, :cond_1

    const v1, 0x2a9c68ab

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "nativeDisplay"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    move p0, v3

    goto :goto_1

    :cond_1
    const-string v0, "video"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    move p0, v2

    goto :goto_1

    :cond_2
    const-string v0, "htmlDisplay"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    const/4 p0, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 p0, -0x1

    :goto_1
    if-eqz p0, :cond_6

    if-eq p0, v3, :cond_5

    if-eq p0, v2, :cond_4

    const/4 p0, 0x0

    return-object p0

    :cond_4
    sget-object p0, Lc/d/b/a/e/a/rl1;->f:Lc/d/b/a/e/a/rl1;

    return-object p0

    :cond_5
    sget-object p0, Lc/d/b/a/e/a/rl1;->e:Lc/d/b/a/e/a/rl1;

    return-object p0

    :cond_6
    sget-object p0, Lc/d/b/a/e/a/rl1;->d:Lc/d/b/a/e/a/rl1;

    return-object p0
.end method


# virtual methods
.method public final D(Lc/d/b/a/c/a;)V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    sget-object v0, Lc/d/b/a/e/a/kl1;->a:Lc/d/b/a/e/a/ll1;

    .line 4
    iget-boolean v0, v0, Lc/d/b/a/e/a/ll1;->a:Z

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Lc/d/b/a/e/a/ml1;

    if-eqz v0, :cond_1

    check-cast p1, Lc/d/b/a/e/a/ml1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ml1;->c()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final Z(Lc/d/b/a/c/a;)V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    sget-object v0, Lc/d/b/a/e/a/kl1;->a:Lc/d/b/a/e/a/ll1;

    .line 4
    iget-boolean v0, v0, Lc/d/b/a/e/a/ll1;->a:Z

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Lc/d/b/a/e/a/ml1;

    if-eqz v0, :cond_1

    check-cast p1, Lc/d/b/a/e/a/ml1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ml1;->a()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final a0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/kg;Lc/d/b/a/e/a/jg;Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 6

    sget-object p3, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p4, p4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p4, p3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_5

    .line 3
    sget-object p3, Lc/d/b/a/e/a/kl1;->a:Lc/d/b/a/e/a/ll1;

    .line 4
    iget-boolean p3, p3, Lc/d/b/a/e/a/ll1;->a:Z

    if-nez p3, :cond_0

    goto/16 :goto_1

    :cond_0
    const-string p3, "Google"

    .line 5
    invoke-static {p3, p1}, Lc/d/b/a/e/a/vl1;->a(Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/vl1;

    move-result-object v1

    const-string p1, "javascript"

    invoke-static {p1}, Lc/d/b/a/e/a/fv0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/ul1;

    move-result-object p1

    .line 6
    iget-object p3, p7, Lc/d/b/a/e/a/jg;->b:Ljava/lang/String;

    .line 7
    invoke-static {p3}, Lc/d/b/a/e/a/fv0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/rl1;

    move-result-object p3

    sget-object p4, Lc/d/b/a/e/a/ul1;->e:Lc/d/b/a/e/a/ul1;

    if-ne p1, p4, :cond_1

    const-string p1, "Omid html session error; Unable to parse impression owner: javascript"

    goto :goto_0

    :cond_1
    if-nez p3, :cond_2

    invoke-static {p7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    new-instance p3, Ljava/lang/StringBuilder;

    add-int/lit8 p2, p2, 0x38

    invoke-direct {p3, p2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string p2, "Omid html session error; Unable to parse creative type: "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_2
    invoke-static {p5}, Lc/d/b/a/e/a/fv0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/ul1;

    move-result-object p7

    sget-object v0, Lc/d/b/a/e/a/rl1;->f:Lc/d/b/a/e/a/rl1;

    if-ne p3, v0, :cond_4

    if-ne p7, p4, :cond_4

    invoke-static {p5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "Omid html session error; Video events owner unknown for video creative: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p3

    if-eqz p3, :cond_3

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_3
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, p2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    goto :goto_1

    .line 8
    :cond_4
    new-instance p4, Lc/d/b/a/e/a/ol1;

    sget-object v5, Lc/d/b/a/e/a/pl1;->c:Lc/d/b/a/e/a/pl1;

    const/4 v3, 0x0

    move-object v0, p4

    move-object v2, p2

    move-object v4, p8

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/ol1;-><init>(Lc/d/b/a/e/a/vl1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/pl1;)V

    .line 9
    iget-object p2, p6, Lc/d/b/a/e/a/kg;->b:Ljava/lang/String;

    .line 10
    invoke-static {p2}, Lc/d/b/a/e/a/fv0;->b(Ljava/lang/String;)Lc/d/b/a/e/a/tl1;

    move-result-object p2

    const-string p5, "ImpressionType is null"

    .line 11
    invoke-static {p2, p5}, Lc/d/b/a/e/a/wh1;->T(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p5, "Impression owner is null"

    invoke-static {p1, p5}, Lc/d/b/a/e/a/wh1;->T(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p3, p2}, Lc/d/b/a/e/a/wh1;->R0(Lc/d/b/a/e/a/ul1;Lc/d/b/a/e/a/rl1;Lc/d/b/a/e/a/tl1;)V

    new-instance p5, Lc/d/b/a/e/a/nl1;

    invoke-direct {p5, p3, p2, p1, p7}, Lc/d/b/a/e/a/nl1;-><init>(Lc/d/b/a/e/a/rl1;Lc/d/b/a/e/a/tl1;Lc/d/b/a/e/a/ul1;Lc/d/b/a/e/a/ul1;)V

    .line 12
    invoke-static {p5, p4}, Lc/d/b/a/e/a/ml1;->f(Lc/d/b/a/e/a/nl1;Lc/d/b/a/e/a/ol1;)Lc/d/b/a/e/a/ml1;

    move-result-object p1

    .line 13
    new-instance p2, Lc/d/b/a/c/b;

    invoke-direct {p2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    :goto_1
    const/4 p2, 0x0

    :goto_2
    return-object p2
.end method

.method public final b0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/kg;Lc/d/b/a/e/a/jg;Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 6

    sget-object p3, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p4, p4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p4, p3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    const/4 p4, 0x0

    if-eqz p3, :cond_5

    .line 3
    sget-object p3, Lc/d/b/a/e/a/kl1;->a:Lc/d/b/a/e/a/ll1;

    .line 4
    iget-boolean p3, p3, Lc/d/b/a/e/a/ll1;->a:Z

    if-nez p3, :cond_0

    goto/16 :goto_2

    .line 5
    :cond_0
    invoke-static {p6, p1}, Lc/d/b/a/e/a/vl1;->a(Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/vl1;

    move-result-object v1

    const-string p1, "javascript"

    invoke-static {p1}, Lc/d/b/a/e/a/fv0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/ul1;

    move-result-object p1

    invoke-static {p5}, Lc/d/b/a/e/a/fv0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/ul1;

    move-result-object p3

    .line 6
    iget-object p6, p8, Lc/d/b/a/e/a/jg;->b:Ljava/lang/String;

    .line 7
    invoke-static {p6}, Lc/d/b/a/e/a/fv0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/rl1;

    move-result-object p6

    sget-object v0, Lc/d/b/a/e/a/ul1;->e:Lc/d/b/a/e/a/ul1;

    if-ne p1, v0, :cond_1

    const-string p1, "Omid js session error; Unable to parse impression owner: javascript"

    goto :goto_0

    :cond_1
    if-nez p6, :cond_2

    invoke-static {p8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    new-instance p3, Ljava/lang/StringBuilder;

    add-int/lit8 p2, p2, 0x36

    invoke-direct {p3, p2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string p2, "Omid js session error; Unable to parse creative type: "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-object p4

    :cond_2
    sget-object p8, Lc/d/b/a/e/a/rl1;->f:Lc/d/b/a/e/a/rl1;

    if-ne p6, p8, :cond_4

    if-ne p3, v0, :cond_4

    invoke-static {p5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "Omid js session error; Video events owner unknown for video creative: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p3

    if-eqz p3, :cond_3

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, p2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_1
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-object p4

    .line 8
    :cond_4
    new-instance p4, Lc/d/b/a/e/a/ol1;

    sget-object v5, Lc/d/b/a/e/a/pl1;->e:Lc/d/b/a/e/a/pl1;

    const/4 v3, 0x0

    move-object v0, p4

    move-object v2, p2

    move-object v4, p9

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/ol1;-><init>(Lc/d/b/a/e/a/vl1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/pl1;)V

    .line 9
    iget-object p2, p7, Lc/d/b/a/e/a/kg;->b:Ljava/lang/String;

    .line 10
    invoke-static {p2}, Lc/d/b/a/e/a/fv0;->b(Ljava/lang/String;)Lc/d/b/a/e/a/tl1;

    move-result-object p2

    const-string p5, "ImpressionType is null"

    .line 11
    invoke-static {p2, p5}, Lc/d/b/a/e/a/wh1;->T(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p5, "Impression owner is null"

    invoke-static {p1, p5}, Lc/d/b/a/e/a/wh1;->T(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p6, p2}, Lc/d/b/a/e/a/wh1;->R0(Lc/d/b/a/e/a/ul1;Lc/d/b/a/e/a/rl1;Lc/d/b/a/e/a/tl1;)V

    new-instance p5, Lc/d/b/a/e/a/nl1;

    invoke-direct {p5, p6, p2, p1, p3}, Lc/d/b/a/e/a/nl1;-><init>(Lc/d/b/a/e/a/rl1;Lc/d/b/a/e/a/tl1;Lc/d/b/a/e/a/ul1;Lc/d/b/a/e/a/ul1;)V

    .line 12
    invoke-static {p5, p4}, Lc/d/b/a/e/a/ml1;->f(Lc/d/b/a/e/a/nl1;Lc/d/b/a/e/a/ol1;)Lc/d/b/a/e/a/ml1;

    move-result-object p1

    .line 13
    new-instance p2, Lc/d/b/a/c/b;

    invoke-direct {p2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    return-object p2

    :cond_5
    :goto_2
    return-object p4
.end method

.method public final c0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 7

    const-string v3, ""

    const-string v4, "javascript"

    const-string v6, "Google"

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    invoke-virtual/range {v0 .. v6}, Lc/d/b/a/e/a/fv0;->f0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/c/a;

    move-result-object p1

    return-object p1
.end method

.method public final d0(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    sget-object p1, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const-string p1, "a.1.3.3-google_20200416"

    return-object p1
.end method

.method public final e0(Lc/d/b/a/c/a;Landroid/view/View;)V
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 3
    sget-object v0, Lc/d/b/a/e/a/kl1;->a:Lc/d/b/a/e/a/ll1;

    .line 4
    iget-boolean v0, v0, Lc/d/b/a/e/a/ll1;->a:Z

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Lc/d/b/a/e/a/ml1;

    if-eqz v0, :cond_2

    check-cast p1, Lc/d/b/a/e/a/ml1;

    sget-object v0, Lc/d/b/a/e/a/w2;->T2:Lc/d/b/a/e/a/o2;

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 7
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lc/d/b/a/e/a/sl1;->d:Lc/d/b/a/e/a/sl1;

    const-string v1, "Ad overlay"

    invoke-virtual {p1, p2, v0, v1}, Lc/d/b/a/e/a/ml1;->d(Landroid/view/View;Lc/d/b/a/e/a/sl1;Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ml1;->e(Landroid/view/View;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final f0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 6

    sget-object p3, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p4, p4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p4, p3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    const/4 p4, 0x0

    if-eqz p3, :cond_2

    .line 3
    sget-object p3, Lc/d/b/a/e/a/kl1;->a:Lc/d/b/a/e/a/ll1;

    .line 4
    iget-boolean p3, p3, Lc/d/b/a/e/a/ll1;->a:Z

    if-nez p3, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p6, p1}, Lc/d/b/a/e/a/vl1;->a(Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/vl1;

    move-result-object v1

    const-string p1, "javascript"

    invoke-static {p1}, Lc/d/b/a/e/a/fv0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/ul1;

    move-result-object p1

    invoke-static {p5}, Lc/d/b/a/e/a/fv0;->a(Ljava/lang/String;)Lc/d/b/a/e/a/ul1;

    move-result-object p3

    sget-object p5, Lc/d/b/a/e/a/ul1;->e:Lc/d/b/a/e/a/ul1;

    if-ne p1, p5, :cond_1

    return-object p4

    .line 6
    :cond_1
    new-instance p5, Lc/d/b/a/e/a/ol1;

    sget-object v5, Lc/d/b/a/e/a/pl1;->c:Lc/d/b/a/e/a/pl1;

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p5

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/ol1;-><init>(Lc/d/b/a/e/a/vl1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/pl1;)V

    const-string p2, "Impression owner is null"

    .line 7
    invoke-static {p1, p2}, Lc/d/b/a/e/a/wh1;->T(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p4, p4}, Lc/d/b/a/e/a/wh1;->R0(Lc/d/b/a/e/a/ul1;Lc/d/b/a/e/a/rl1;Lc/d/b/a/e/a/tl1;)V

    new-instance p2, Lc/d/b/a/e/a/nl1;

    invoke-direct {p2, p4, p4, p1, p3}, Lc/d/b/a/e/a/nl1;-><init>(Lc/d/b/a/e/a/rl1;Lc/d/b/a/e/a/tl1;Lc/d/b/a/e/a/ul1;Lc/d/b/a/e/a/ul1;)V

    .line 8
    invoke-static {p2, p5}, Lc/d/b/a/e/a/ml1;->f(Lc/d/b/a/e/a/nl1;Lc/d/b/a/e/a/ol1;)Lc/d/b/a/e/a/ml1;

    move-result-object p1

    .line 9
    new-instance p2, Lc/d/b/a/c/b;

    invoke-direct {p2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    return-object p2

    :cond_2
    :goto_0
    return-object p4
.end method

.method public final g0(Lc/d/b/a/c/a;Landroid/view/View;)V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    sget-object v0, Lc/d/b/a/e/a/kl1;->a:Lc/d/b/a/e/a/ll1;

    .line 4
    iget-boolean v0, v0, Lc/d/b/a/e/a/ll1;->a:Z

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Lc/d/b/a/e/a/ml1;

    if-eqz v0, :cond_1

    check-cast p1, Lc/d/b/a/e/a/ml1;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ml1;->b(Landroid/view/View;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final h0(Landroid/content/Context;)Z
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/w2;->O2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const-string p1, "Omid flag is disabled"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1

    .line 3
    :cond_0
    sget-object v0, Lc/d/b/a/e/a/kl1;->a:Lc/d/b/a/e/a/ll1;

    .line 4
    iget-boolean v2, v0, Lc/d/b/a/e/a/ll1;->a:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    return v3

    .line 5
    :cond_1
    sget-object v2, Lc/d/b/a/e/a/w2;->Q2:Lc/d/b/a/e/a/o2;

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 7
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/ll1;->a(Landroid/content/Context;)V

    .line 9
    iget-boolean p1, v0, Lc/d/b/a/e/a/ll1;->a:Z

    return p1

    .line 10
    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/ll1;->a(Landroid/content/Context;)V

    return v3
.end method
